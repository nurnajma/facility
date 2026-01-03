package com.example.facilitybooking.models;

import com.google.gson.annotations.SerializedName;

/**
 * Matches the User response from PRESTige API
 */
public class User {
    private String id;
    private String username;
    private String email;
    private String name;
    private String token; // PRESTige often returns a token or status

    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public String getToken() { return token; }
}