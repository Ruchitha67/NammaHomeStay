package com.example.nammahomestay;

/**
 * Model class for Local Attractions.
 */
public class Attraction {
    private String name;
    private int imageResId;

    public Attraction(String name, int imageResId) {
        this.name = name;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public int getImageResId() { return imageResId; }
}