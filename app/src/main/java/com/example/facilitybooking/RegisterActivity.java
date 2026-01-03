package com.example.facilitybooking;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/**
 * RegisterActivity handles user account creation via the PRESTige REST API.
 */
public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etName, etEmail, etPassword, etConfirmPassword;
    private MaterialButton btnRegister;
    private TextView tvLogin;

    // TODO: Update this URL with your actual student ID from the lab manual
    private static final String BASE_URL = "http://aptitude.my/2023268698/api/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Link UI components to XML IDs
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);

        // Register button click logic
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptRegistration();
            }
        });

        // Redirect back to LoginActivity
        tvLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Returns to previous activity in stack
            }
        });
    }

    private void attemptRegistration() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirm = etConfirmPassword.getText().toString().trim();

        // 1. Basic Validation
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            displayAlert("Registration Error", "All fields must be filled.");
            return;
        }

        if (!password.equals(confirm)) {
            displayAlert("Registration Error", "Passwords do not match.");
            return;
        }

        // 2. Initialize Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        PrestigeApi api = retrofit.create(PrestigeApi.class);

        // 3. Prepare the Network Call
        Call<Void> registerCall = api.registerUser(name, email, password);

        // 4. Execute Asynchronously
        registerCall.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    // Success!
                    Toast.makeText(RegisterActivity.this, "Account created successfully!", Toast.LENGTH_SHORT).show();
                    finish(); // Close activity and go back to login
                } else {
                    // Server returned error (e.g. 400 or 500)
                    displayAlert("Server Error", "Registration failed. Error code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                // Connection error or timeout
                Log.e("MyApp:", t.getMessage());
                displayAlert("Network Error", "Unable to connect to PRESTige server: " + t.getMessage());
            }
        });
    }

    /**
     * Standard Alert Dialog as per lab manual pattern
     */
    public void displayAlert(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title)
                .setMessage(message)
                .setCancelable(false)
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    /**
     * Retrofit API Interface
     */
    interface PrestigeApi {
        @FormUrlEncoded
        @POST("api/register")
        Call<Void> registerUser(
                @Field("name") String name,
                @Field("email") String email,
                @Field("password") String password
        );
    }
}