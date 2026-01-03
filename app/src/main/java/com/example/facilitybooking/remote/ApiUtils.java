package com.example.facilitybooking.remote;

public class ApiUtils {
    // Replace <student-id> with your actual student ID from the lab
    public static final String BASE_URL = "http://aptitude.my/2023268698/api/";

    public static UserService getUserService() {
        return RetrofitClient.getClient(BASE_URL).create(UserService.class);
    }
}