package com.chs.rxhms.Gps.dto;

import lombok.Data;

@Data
public class OrderRequest {
    private String itemName;
    private Long customerId;
    private Long shopId;
    private Double customerLat;
    private Double customerLng;
    private String customerAddress;
}