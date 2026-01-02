package com.example.facilitybooking.models;

/**
 * Model class representing a Facility.
 * Used for both User and Admin sides to map JSON data from MySQL.
 */
public class Facility {
    private String id;
    private String name;
    private String location;
    private String category;
    private String imageUrl;

    public Facility(String id, String name, String location, String category, String imageUrl) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.category = category;
        this.imageUrl = imageUrl;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getCategory() { return category; }
    public String getImageUrl() { return imageUrl; }
}