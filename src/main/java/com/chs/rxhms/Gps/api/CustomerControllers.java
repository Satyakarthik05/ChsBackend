package com.chs.rxhms.Gps.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.chs.rxhms.Gps.entity.Customer;
import com.chs.rxhms.Gps.entity.Shop;
import com.chs.rxhms.Gps.repository.GpsCustomerRepository;
import com.chs.rxhms.Gps.repository.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerControllers {

    @Autowired
    private GpsCustomerRepository customerRepository;

    @Autowired
    private ShopRepository shopRepository;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Customer customer) {
        try {
            if (customer.getEmail() == null || customer.getPassword() == null) {
                return ResponseEntity.badRequest().body("Email and password must not be null");
            }
            if (customerRepository.findByEmail(customer.getEmail()).isPresent()) {
                return ResponseEntity.badRequest().body("Email already exists");
            }
            return ResponseEntity.ok(customerRepository.save(customer));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Registration failed: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        try {
            String email = credentials.get("email");
            String password = credentials.get("password");
            
            if (email == null || password == null) {
                return ResponseEntity.badRequest().body("Email and password required");
            }
            
            Customer customer = customerRepository.findByEmailAndPassword(email, password);
            if (customer == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(customer);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Login failed: " + e.getMessage());
        }
    }

    @PutMapping("/location/{customerId}")
    public ResponseEntity<?> updateLocation(@PathVariable Long customerId, 
                                          @RequestBody Map<String, Double> loc) {
        try {
            Customer customer = customerRepository.findById(customerId).orElse(null);
            if (customer == null) {
                return ResponseEntity.notFound().build();
            }

            Double lat = loc.get("lat");
            Double lng = loc.get("lng");

            if (lat == null || lng == null) {
                return ResponseEntity.badRequest().body("Latitude and longitude required");
            }

            if (lat < -90 || lat > 90 || lng < -180 || lng > 180) {
                return ResponseEntity.badRequest().body("Invalid coordinates");
            }

            customer.setLatitude(lat);
            customer.setLongitude(lng);
            return ResponseEntity.ok(customerRepository.save(customer));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Location update failed: " + e.getMessage());
        }
    }

    @PutMapping("/address/{customerId}")
    public ResponseEntity<?> updateAddress(@PathVariable Long customerId, 
                                         @RequestBody Map<String, Object> addressData) {
        try {
            Customer customer = customerRepository.findById(customerId).orElse(null);
            if (customer == null) {
                return ResponseEntity.notFound().build();
            }

            if (addressData.containsKey("latitude")) {
                try {
                    double lat = Double.parseDouble(addressData.get("latitude").toString());
                    if (lat < -90 || lat > 90) {
                        return ResponseEntity.badRequest().body("Invalid latitude");
                    }
                    customer.setLatitude(lat);
                } catch (NumberFormatException e) {
                    return ResponseEntity.badRequest().body("Invalid latitude format");
                }
            }

            if (addressData.containsKey("longitude")) {
                try {
                    double lng = Double.parseDouble(addressData.get("longitude").toString());
                    if (lng < -180 || lng > 180) {
                        return ResponseEntity.badRequest().body("Invalid longitude");
                    }
                    customer.setLongitude(lng);
                } catch (NumberFormatException e) {
                    return ResponseEntity.badRequest().body("Invalid longitude format");
                }
            }

            if (addressData.containsKey("location")) {
                customer.setLocation(addressData.get("location").toString());
            }

            if (addressData.containsKey("pincode")) {
                customer.setPincode(addressData.get("pincode").toString());
            }

            return ResponseEntity.ok(customerRepository.save(customer));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Address update failed: " + e.getMessage());
        }
    }

    @GetMapping("/shops/{customerId}")
    public ResponseEntity<?> getShopsForCustomer(@PathVariable Long customerId) {
        try {
            Customer customer = customerRepository.findById(customerId).orElse(null);
            if (customer == null) {
                return ResponseEntity.notFound().build();
            }

            if (customer.getLatitude() == null || customer.getLongitude() == null) {
                return ResponseEntity.badRequest().body("Customer location not set");
            }

            List<Shop> shops = shopRepository.findAll();
            List<Map<String, Object>> result = new ArrayList<>();

            for (Shop shop : shops) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", shop.getId());
                map.put("name", shop.getName());
                map.put("location", shop.getLocation());
                map.put("pincode", shop.getPincode());
                map.put("coordinatesJson", shop.getCoordinatesJson());

                List<Map<String, Double>> polygon = parseJsonCoords(shop.getCoordinatesJson());
                if (!polygon.isEmpty()) {
                    boolean isInside = isInsidePolygon(
                        customer.getLatitude(), 
                        customer.getLongitude(), 
                        polygon
                    );
                    map.put("isInside", isInside);

                    double straightDistance = calculateDistance(
                        customer.getLatitude(),
                        customer.getLongitude(),
                        polygon.get(0).get("lat"),
                        polygon.get(0).get("lng")
                    );
                    map.put("straightDistance", straightDistance);
                }
                result.add(map);
            }

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to get shops: " + e.getMessage());
        }
    }

    private List<Map<String, Double>> parseJsonCoords(String json) {
        try {
            return new ObjectMapper().readValue(json, new TypeReference<List<Map<String, Double>>>() {});
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private boolean isInsidePolygon(double x, double y, List<Map<String, Double>> polygon) {
        int crossings = 0;
        for (int i = 0; i < polygon.size(); i++) {
            Map<String, Double> a = polygon.get(i);
            Map<String, Double> b = polygon.get((i + 1) % polygon.size());

            if (((a.get("lng") > y) != (b.get("lng") > y)) &&
                    (x < (b.get("lat") - a.get("lat")) * (y - a.get("lng")) / (b.get("lng") - a.get("lng")) + a.get("lat"))) {
                crossings++;
            }
        }
        return crossings % 2 != 0;
    }

    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        double R = 6371e3;
        double φ1 = Math.toRadians(lat1);
        double φ2 = Math.toRadians(lat2);
        double Δφ = Math.toRadians(lat2 - lat1);
        double Δλ = Math.toRadians(lon2 - lon1);

        double a = Math.sin(Δφ / 2) * Math.sin(Δφ / 2)
                + Math.cos(φ1) * Math.cos(φ2)
                * Math.sin(Δλ / 2) * Math.sin(Δλ / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return (R * c) / 1000;
    }
}