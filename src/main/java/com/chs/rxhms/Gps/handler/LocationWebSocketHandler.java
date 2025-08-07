package com.chs.rxhms.Gps.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.chs.rxhms.Gps.entity.DeliveryBoy;
import com.chs.rxhms.Gps.entity.Order;
import com.chs.rxhms.Gps.repository.DeliveryBoyRepository;
import com.chs.rxhms.Gps.repository.OrderRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class LocationWebSocketHandler extends TextWebSocketHandler {

    private final Map<Long, WebSocketSession> deliveryBoySessions = new ConcurrentHashMap<>();
    private final Map<Long, WebSocketSession> customerSessions = new ConcurrentHashMap<>();

    private final OrderRepository orderRepository;
    private final DeliveryBoyRepository deliveryBoyRepository;
    private final ObjectMapper objectMapper;

    public LocationWebSocketHandler(
            OrderRepository orderRepository,
            DeliveryBoyRepository deliveryBoyRepository,
            ObjectMapper objectMapper
    ) {
        this.orderRepository = orderRepository;
        this.deliveryBoyRepository = deliveryBoyRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        Map<String, String> params = getQueryParams(session.getUri().getQuery());
        if (params == null || !params.containsKey("userId") || !params.containsKey("userType")) {
            session.close(CloseStatus.BAD_DATA);
            return;
        }

        try {
            Long userId = Long.parseLong(params.get("userId"));
            String userType = params.get("userType");

            if ("delivery".equals(userType)) {
                deliveryBoySessions.put(userId, session);
                notifyActiveOrders(userId);
            } else if ("customer".equals(userType)) {
                customerSessions.put(userId, session);
            }
        } catch (NumberFormatException e) {
            session.close(CloseStatus.BAD_DATA);
        }
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        if ("ping".equals(message.getPayload())) {
            sendSafe(session, new TextMessage("pong"));
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        deliveryBoySessions.entrySet().removeIf(entry -> entry.getValue().getId().equals(session.getId()));
        customerSessions.entrySet().removeIf(entry -> entry.getValue().getId().equals(session.getId()));
    }

    public void notifyLocationUpdate(Long deliveryBoyId, Double lat, Double lng) throws IOException {
        DeliveryBoy deliveryBoy = deliveryBoyRepository.findById(deliveryBoyId).orElse(null);
        if (deliveryBoy == null) return;

        // Notify delivery boy session
        WebSocketSession dbSession = deliveryBoySessions.get(deliveryBoyId);
        if (dbSession != null && dbSession.isOpen()) {
            Map<String, Object> message = new HashMap<>();
            message.put("type", "location_update");
            message.put("lat", lat);
            message.put("lng", lng);
            sendSafe(dbSession, new TextMessage(objectMapper.writeValueAsString(message)));
        }

        // Notify customers of active orders
        List<Order> activeOrders = orderRepository.findByDeliveryBoyIdAndStatusIn(
                deliveryBoyId,
                List.of("ACCEPTED", "IN_TRANSIT")
        );

        for (Order order : activeOrders) {
            WebSocketSession customerSession = customerSessions.get(order.getCustomerId());
            if (customerSession != null && customerSession.isOpen()) {
                Map<String, Object> message = new HashMap<>();
                message.put("type", "delivery_location");
                message.put("orderId", order.getId());
                message.put("lat", lat);
                message.put("lng", lng);
                message.put("distance", calculateDistance(
                        order.getCustomerLocation().getCustomerLat(),
                        order.getCustomerLocation().getCustomerLng(),
                        lat,
                        lng
                ));
                sendSafe(customerSession, new TextMessage(objectMapper.writeValueAsString(message)));
            }
        }
    }

    public void notifyOrderStatusChange(Long customerId, Long orderId, String status) throws IOException {
        WebSocketSession session = customerSessions.get(customerId);
        if (session != null && session.isOpen()) {
            Map<String, Object> message = new HashMap<>();
            message.put("type", "status_change");
            message.put("orderId", orderId);
            message.put("status", status);
            sendSafe(session, new TextMessage(objectMapper.writeValueAsString(message)));
        }
    }

    public void notifyOrderAssigned(Long customerId, Long orderId, Long deliveryBoyId) throws IOException {
        WebSocketSession session = customerSessions.get(customerId);
        if (session != null && session.isOpen()) {
            Map<String, Object> message = new HashMap<>();
            message.put("type", "delivery_assigned");
            message.put("orderId", orderId);
            message.put("deliveryBoyId", deliveryBoyId);

            deliveryBoyRepository.findById(deliveryBoyId).ifPresent(deliveryBoy ->
                    message.put("deliveryBoyName", deliveryBoy.getName())
            );

            sendSafe(session, new TextMessage(objectMapper.writeValueAsString(message)));
        }
    }

    private void notifyActiveOrders(Long deliveryBoyId) throws IOException {
        List<Order> activeOrders = orderRepository.findByDeliveryBoyIdAndStatusIn(
                deliveryBoyId,
                List.of("ACCEPTED", "IN_TRANSIT")
        );

        WebSocketSession session = deliveryBoySessions.get(deliveryBoyId);
        if (session != null && session.isOpen()) {
            Map<String, Object> message = new HashMap<>();
            message.put("type", "active_orders");
            message.put("orders", activeOrders);
            sendSafe(session, new TextMessage(objectMapper.writeValueAsString(message)));
        }
    }

    private Map<String, String> getQueryParams(String query) {
        Map<String, String> params = new HashMap<>();
        if (query != null) {
            for (String param : query.split("&")) {
                String[] pair = param.split("=");
                if (pair.length == 2) {
                    params.put(pair[0], pair[1]);
                }
            }
        }
        return params;
    }

    private double calculateDistance(double lat1, double lng1, double lat2, double lng2) {
        final int R = 6371; // Earth radius in km
        double latDistance = Math.toRadians(lat2 - lat1);
        double lngDistance = Math.toRadians(lng2 - lng1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                 + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                 * Math.sin(lngDistance / 2) * Math.sin(lngDistance / 2);
        return R * (2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a)));
    }

    private void sendSafe(WebSocketSession session, TextMessage message) {
        synchronized (session) {
            try {
                if (session.isOpen()) {
                    session.sendMessage(message);
                }
            } catch (IOException e) {
                System.err.println("❌ Error sending WebSocket message: " + e.getMessage());
            }
        }
    }
}
