package com.example.listactivity;

public class Fruit {
    private String name;
    private int imageRes;
    private String description;

    public Fruit(String name, int imageRes, String description) {
        this.name = name;
        this.imageRes = imageRes;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public int getImageRes() {
        return imageRes;
    }

    public String getDescription() {
        return description;
    }
}

