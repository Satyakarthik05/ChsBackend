package com.chs.rxhms.Gps.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "shop")
public class Shop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private String pincode;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String coordinatesJson;

    public Shop() {
    }

    public Shop(String name, String location, String pincode, String coordinatesJson) {
        this.name = name;
        this.location = location;
        this.pincode = pincode;
        this.coordinatesJson = coordinatesJson;
    }

    // Getters and Setters
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    public String getCoordinatesJson() { return coordinatesJson; }
    public void setCoordinatesJson(String coordinatesJson) { this.coordinatesJson = coordinatesJson; }
}
