package com.chs.rxhms.Gps.api;

import com.chs.rxhms.Gps.dto.OrderRequest;
import com.chs.rxhms.Gps.dto.StatusUpdateRequest;
import com.chs.rxhms.Gps.handler.LocationWebSocketHandler;
import com.chs.rxhms.Gps.entity.Order;
import com.chs.rxhms.Gps.repository.DeliveryBoyRepository;
import com.chs.rxhms.Gps.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepository;
    private final DeliveryBoyRepository deliveryBoyRepository;
    private final LocationWebSocketHandler locationWebSocketHandler;

    public OrderController(OrderRepository orderRepository,
                         DeliveryBoyRepository deliveryBoyRepository,
                         LocationWebSocketHandler locationWebSocketHandler) {
        this.orderRepository = orderRepository;
        this.deliveryBoyRepository = deliveryBoyRepository;
        this.locationWebSocketHandler = locationWebSocketHandler;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest orderRequest) {
        try {
            Order order = new Order();
            order.setItemName(orderRequest.getItemName());
            order.setCustomerId(orderRequest.getCustomerId());
            order.setShopId(orderRequest.getShopId());
            
            Order.CustomerLocation customerLocation = new Order.CustomerLocation();
            customerLocation.setCustomerLat(orderRequest.getCustomerLat());
            customerLocation.setCustomerLng(orderRequest.getCustomerLng());
            customerLocation.setCustomerAddress(orderRequest.getCustomerAddress());
            order.setCustomerLocation(customerLocation);
            
            order.setStatus("PENDING");
            Order savedOrder = orderRepository.save(order);
            
            return ResponseEntity.ok(savedOrder);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Order creation failed: " + e.getMessage());
        }
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<?> getOrderById(@PathVariable Long orderId) {
        try {
            Order order = orderRepository.findById(orderId).orElse(null);
            if (order == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to get order: " + e.getMessage());
        }
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<?> getCustomerOrders(@PathVariable Long customerId) {
        try {
            List<Order> orders = orderRepository.findByCustomerId(customerId);
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to get orders: " + e.getMessage());
        }
    }

    @GetMapping("/available")
    public ResponseEntity<?> getAvailableOrders() {
        try {
            List<Order> orders = orderRepository.findByStatus("PENDING");
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to get available orders: " + e.getMessage());
        }
    }

    @PutMapping("/{orderId}/status")
public ResponseEntity<?> updateOrderStatus(
        @PathVariable Long orderId,
        @RequestBody StatusUpdateRequest request) {

    try {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) {
            return ResponseEntity.notFound().build();
        }

        order.setStatus(request.getStatus());
        orderRepository.save(order);

        if (order.getCustomerId() != null) {
            locationWebSocketHandler.notifyOrderStatusChange(
                order.getCustomerId(),
                order.getId(),
                request.getStatus()
            );
        }

        return ResponseEntity.ok(order);
    } catch (Exception e) {
        return ResponseEntity.internalServerError().body("Failed to update order status: " + e.getMessage());
    }
}


    @PutMapping("/{orderId}/delivery-location")
    public ResponseEntity<?> updateDeliveryLocation(
            @PathVariable Long orderId,
            @RequestBody Order.DeliveryBoyLocation location) {
        try {
            Order order = orderRepository.findById(orderId).orElse(null);
            if (order == null) {
                return ResponseEntity.notFound().build();
            }
            
            // Only update if location changed significantly
            if (order.getDeliveryBoyLocation() != null &&
                Math.abs(order.getDeliveryBoyLocation().getDeliveryBoyLat() - location.getDeliveryBoyLat()) < 0.0001 &&
                Math.abs(order.getDeliveryBoyLocation().getDeliveryBoyLng() - location.getDeliveryBoyLng()) < 0.0001) {
                return ResponseEntity.ok().build();
            }
            
            order.setDeliveryBoyLocation(location);
            Order updatedOrder = orderRepository.save(order);
            
            if (order.getDeliveryBoyId() != null && order.getCustomerId() != null) {
                locationWebSocketHandler.notifyLocationUpdate(
                    order.getDeliveryBoyId(),
                    location.getDeliveryBoyLat(),
                    location.getDeliveryBoyLng()
                );
            }
            
            return ResponseEntity.ok(updatedOrder);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Location update failed: " + e.getMessage());
        }
    }

    @PutMapping("/{orderId}/assign/{deliveryBoyId}")
    public ResponseEntity<?> assignDeliveryBoy(
            @PathVariable Long orderId,
            @PathVariable Long deliveryBoyId) {
        try {
            Order order = orderRepository.findById(orderId).orElse(null);
            if (order == null) {
                return ResponseEntity.notFound().build();
            }
            
            // Get delivery boy's current location
            var deliveryBoy = deliveryBoyRepository.findById(deliveryBoyId);
            if (deliveryBoy.isPresent() && 
                deliveryBoy.get().getLatitude() != null && 
                deliveryBoy.get().getLongitude() != null) {
                
                Order.DeliveryBoyLocation location = new Order.DeliveryBoyLocation();
                location.setDeliveryBoyLat(deliveryBoy.get().getLatitude());
                location.setDeliveryBoyLng(deliveryBoy.get().getLongitude());
                order.setDeliveryBoyLocation(location);
            }
            
            order.setDeliveryBoyId(deliveryBoyId);
            order.setStatus("ACCEPTED");
            Order savedOrder = orderRepository.save(order);
            
            if (order.getCustomerId() != null) {
                locationWebSocketHandler.notifyOrderAssigned(
                    order.getCustomerId(), 
                    orderId, 
                    deliveryBoyId
                );
            }
            
            return ResponseEntity.ok(savedOrder);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Assignment failed: " + e.getMessage());
        }
    }
    @GetMapping("/delivery-boy/{deliveryBoyId}")
public ResponseEntity<?> getDeliveryBoyOrders(@PathVariable Long deliveryBoyId) {
    try {
        List<Order> orders = orderRepository.findByDeliveryBoyId(deliveryBoyId);
        return ResponseEntity.ok(orders);
    } catch (Exception e) {
        return ResponseEntity.internalServerError().body("Failed to get orders");
    }
}
}