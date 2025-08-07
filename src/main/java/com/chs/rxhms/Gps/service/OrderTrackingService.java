package com.chs.rxhms.Gps.service;

import com.chs.rxhms.Gps.handler.LocationWebSocketHandler;
import com.chs.rxhms.Gps.entity.Order;
import com.chs.rxhms.Gps.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Service
public class OrderTrackingService {

    private final OrderRepository orderRepository;
    private final LocationWebSocketHandler locationWebSocketHandler;

    public OrderTrackingService(OrderRepository orderRepository, 
                              LocationWebSocketHandler locationWebSocketHandler) {
        this.orderRepository = orderRepository;
        this.locationWebSocketHandler = locationWebSocketHandler;
    }

    public List<Order> getActiveOrdersForDeliveryBoy(Long deliveryBoyId) {
        return orderRepository.findByDeliveryBoyIdAndStatusIn(
            deliveryBoyId, 
            Arrays.asList("ACCEPTED", "IN_TRANSIT")
        );
    }

    public Order updateDeliveryLocation(Long orderId, Double lat, Double lng) {
        Order order = orderRepository.findById(orderId).orElseThrow();
        
        // Only update if location changed significantly
        if (order.getDeliveryBoyLocation() != null &&
            Math.abs(order.getDeliveryBoyLocation().getDeliveryBoyLat() - lat) < 0.0001 &&
            Math.abs(order.getDeliveryBoyLocation().getDeliveryBoyLng() - lng) < 0.0001) {
            return order;
        }
        
        Order.DeliveryBoyLocation location = new Order.DeliveryBoyLocation();
        location.setDeliveryBoyLat(lat);
        location.setDeliveryBoyLng(lng);
        order.setDeliveryBoyLocation(location);
        Order updatedOrder = orderRepository.save(order);
        
        try {
            // Notify customer about location update
            locationWebSocketHandler.notifyLocationUpdate(
                order.getDeliveryBoyId(), 
                lat, 
                lng
            );
        } catch (IOException e) {
            // Log the error but don't fail the operation
            System.err.println("Failed to send WebSocket notification: " + e.getMessage());
        }
        
        return updatedOrder;
    }
}