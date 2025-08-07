package com.chs.rxhms.Gps.api;

import com.chs.rxhms.Gps.dto.LocationUpdate;
import com.chs.rxhms.Gps.handler.LocationWebSocketHandler;
import com.chs.rxhms.Gps.entity.DeliveryBoy;
import com.chs.rxhms.Gps.repository.DeliveryBoyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/delivery-boys")
public class DeliveryBoyController {

    @Autowired
    private DeliveryBoyRepository deliveryBoyRepository;
    
    @Autowired
    private LocationWebSocketHandler locationWebSocketHandler;

    // Get all delivery boys
    @GetMapping
    public ResponseEntity<?> getAllDeliveryBoys() {
        try {
            return ResponseEntity.ok(deliveryBoyRepository.findAll());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to get delivery boys");
        }
    }

    // Get specific delivery boy
    @GetMapping("/{id}")
    public ResponseEntity<?> getDeliveryBoyById(@PathVariable Long id) {
        try {
            if (id == null) {
                return ResponseEntity.badRequest().body("ID must not be null");
            }
            Optional<DeliveryBoy> deliveryBoy = deliveryBoyRepository.findById(id);
            return deliveryBoy.map(ResponseEntity::ok)
                            .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to get delivery boy");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody DeliveryBoy deliveryBoy) {
        try {
            if (deliveryBoy.getEmail() == null || deliveryBoy.getPassword() == null) {
                return ResponseEntity.badRequest().body("Email and password must not be null");
            }
            if (deliveryBoyRepository.findByEmail(deliveryBoy.getEmail()).isPresent()) {
                return ResponseEntity.badRequest().body("Email already exists");
            }
            deliveryBoy.setAvailable(true);
            return ResponseEntity.ok(deliveryBoyRepository.save(deliveryBoy));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Registration failed");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody DeliveryBoy deliveryBoy) {
        try {
            if (deliveryBoy.getEmail() == null || deliveryBoy.getPassword() == null) {
                return ResponseEntity.badRequest().body("Email and password required");
            }
            
            Optional<DeliveryBoy> db = deliveryBoyRepository.findByEmailAndPassword(
                deliveryBoy.getEmail(),
                deliveryBoy.getPassword()
            );
            
            if (db.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(db.get());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Login failed");
        }
    }

    @GetMapping("/available")
    public ResponseEntity<?> getAvailableDeliveryBoys() {
        try {
            List<DeliveryBoy> deliveryBoys = deliveryBoyRepository.findByAvailable(true);
            return ResponseEntity.ok(deliveryBoys);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to get delivery boys");
        }
    }

    @PutMapping("/{id}/location")
    public ResponseEntity<?> updateLocation(
            @PathVariable Long id,
            @RequestBody LocationUpdate location) {
        try {
            if (id == null) {
                return ResponseEntity.badRequest().body("ID must not be null");
            }
            
            DeliveryBoy deliveryBoy = deliveryBoyRepository.findById(id).orElse(null);
            if (deliveryBoy == null) {
                return ResponseEntity.notFound().build();
            }

            if (location.getLat() == null || location.getLng() == null) {
                return ResponseEntity.badRequest().body("Latitude and longitude required");
            }

            // Only update if location changed significantly
            if (deliveryBoy.getLatitude() != null && deliveryBoy.getLongitude() != null &&
                Math.abs(deliveryBoy.getLatitude() - location.getLat()) < 0.0001 &&
                Math.abs(deliveryBoy.getLongitude() - location.getLng()) < 0.0001) {
                return ResponseEntity.ok().build();
            }

            deliveryBoy.setLatitude(location.getLat());
            deliveryBoy.setLongitude(location.getLng());
            deliveryBoyRepository.save(deliveryBoy);

            // Notify WebSocket clients
            locationWebSocketHandler.notifyLocationUpdate(id, location.getLat(), location.getLng());

            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Location update failed");
        }
    }

    @PutMapping("/{id}/availability")
    public ResponseEntity<?> updateAvailability(
            @PathVariable Long id,
            @RequestBody Boolean available) {
        try {
            if (id == null) {
                return ResponseEntity.badRequest().body("ID must not be null");
            }
            
            DeliveryBoy deliveryBoy = deliveryBoyRepository.findById(id).orElse(null);
            if (deliveryBoy == null) {
                return ResponseEntity.notFound().build();
            }

            deliveryBoy.setAvailable(available);
            return ResponseEntity.ok(deliveryBoyRepository.save(deliveryBoy));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Availability update failed");
        }
    }
}