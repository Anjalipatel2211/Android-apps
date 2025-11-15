package com.example.info;

public class Car {
    private final String brand;
    private final String model;
    private final String owner;
    private final int logoRes; // Resource ID for logo image

    public Car(String brand, String model, String owner, int logoRes) {
        this.brand = brand;
        this.model = model;
        this.owner = owner;
        this.logoRes = logoRes;
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getOwner() {
        return owner;
    }

    public int getLogoRes() {
        return logoRes;
    }
}
