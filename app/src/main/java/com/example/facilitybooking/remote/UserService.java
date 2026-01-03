package com.example.facilitybooking.remote;

import com.example.facilitybooking.models.User;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/**
 * Matches the PRESTige API endpoints for Authentication.
 */
public interface UserService {

    @FormUrlEncoded
    @POST("api/login")
    Call<User> login(@Field("username") String username, @Field("password") String password);

    @FormUrlEncoded
    @POST("api/register")
    Call<User> register(
            @Field("username") String username,
            @Field("password") String password,
            @Field("email") String email,
            @Field("fullname") String fullname
    );
}