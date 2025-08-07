package com.chs.rxhms.Gps.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "customer_orders")
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String itemName;
    private Long customerId;
    private Long shopId;
    private Long deliveryBoyId;
    
    @Embedded
    private CustomerLocation customerLocation;
    
    @Embedded
    private DeliveryBoyLocation deliveryBoyLocation;
    
    private String status; // PENDING, ACCEPTED, IN_TRANSIT, DELIVERED, CANCELLED
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        status = "PENDING";
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    @Embeddable
    @Data
    public static class CustomerLocation {
        private Double customerLat;
        private Double customerLng;
        private String customerAddress;
    }

    @Embeddable
    @Data
    public static class DeliveryBoyLocation {
        private Double deliveryBoyLat;
        private Double deliveryBoyLng;
    }
}