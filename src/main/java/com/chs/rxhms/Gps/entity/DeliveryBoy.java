package com.chs.rxhms.Gps.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "delivery_boy")
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryBoy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;

    private Double latitude;
    private Double longitude;
    private Boolean available;
}