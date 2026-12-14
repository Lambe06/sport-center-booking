package com.sportcenter.booking.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity //the definition of what is a Court
public class Court {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name; 
    private String sport; 
    private String surfaceType;
    private Double hourlyPrice; 
    private boolean indoor; 

    public Court() {

    }

    public Court(String name, String sport, String surfaceType, Double hourlyPrice, boolean indoor) {
        this.name = name;
        this.sport = sport;
        this.surfaceType = surfaceType;
        this.hourlyPrice = hourlyPrice;
        this.indoor = indoor;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSport() {
        return sport;
    }

    public String getSurfaceType() {
        return surfaceType;
    }

    public Double getHourlyPrice() {
        return hourlyPrice;
    }

    public boolean isIndoor() {
        return indoor;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }

    public void setSurfaceType(String surfaceType) {
        this.surfaceType = surfaceType;
    }

    public void setHourlyPrice(Double hourlyPrice) {
        this.hourlyPrice = hourlyPrice;
    }

    public void setIndoor(boolean indoor) {
        this.indoor = indoor;
    }

    


}

