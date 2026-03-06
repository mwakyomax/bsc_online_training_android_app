package com.example.bsc;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class login extends AppCompatActivity {

    private TextInputEditText editTextEmail, editTextPhone;
    private TextInputLayout textInputLayoutEmail, textInputLayoutPhone;
    private Button buttonLogin;
    private TextView textViewForgotPassword, textViewSignUp;

    private final String ADMIN_EMAIL = "eliezaeliezer1318@gmail.com";
    private final String ADMIN_PHONE = "0745994400";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initializeViews();

        buttonLogin.setOnClickListener(v -> attemptLogin());
        textViewForgotPassword.setOnClickListener(v -> handleForgotPassword());
        textViewSignUp.setOnClickListener(v -> navigateToSignUp());

        setupTextChangeListeners();

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
            }
        });
    }

    private void initializeViews() {
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPhone = findViewById(R.id.editTextPhone);
        textInputLayoutEmail = findViewById(R.id.textInputLayoutEmail);
        textInputLayoutPhone = findViewById(R.id.textInputLayoutPhone);
        buttonLogin = findViewById(R.id.buttonLogin);
        textViewForgotPassword = findViewById(R.id.textViewForgotPassword);
        textViewSignUp = findViewById(R.id.textViewSignUp);
    }

    private void attemptLogin() {
        textInputLayoutEmail.setError(null);
        textInputLayoutPhone.setError(null);

        String email = editTextEmail.getText().toString().trim();
        String phone = editTextPhone.getText().toString().trim();

        if (TextUtils.isEmpty(email)) {
            textInputLayoutEmail.setError("Email is required");
            editTextEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            textInputLayoutEmail.setError("Enter a valid email address");
            editTextEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(phone)) {
            textInputLayoutPhone.setError("Phone number is required");
            editTextPhone.requestFocus();
            return;
        }

        if (phone.length() < 10) {
            textInputLayoutPhone.setError("Enter a valid phone number");
            editTextPhone.requestFocus();
            return;
        }

        buttonLogin.setText("LOGGING IN...");
        buttonLogin.setEnabled(false);

        new android.os.Handler().postDelayed(() -> {
            if (!email.isEmpty() && !phone.isEmpty()) {
                Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(this, dashboard.class);
                intent.putExtra("email", email);
                intent.putExtra("phone", phone);

                boolean isAdmin = email.equals(ADMIN_EMAIL) && phone.equals(ADMIN_PHONE);
                intent.putExtra("isAdmin", isAdmin);

                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
            }

            buttonLogin.setText("LOGIN");
            buttonLogin.setEnabled(true);
        }, 1500);
    }

    private void handleForgotPassword() {
        startActivity(new Intent(this, ForgotPasswordActivity.class));
    }

    private void navigateToSignUp() {
        startActivity(new Intent(this, signup.class));
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    private void setupTextChangeListeners() {
        editTextEmail.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) textInputLayoutEmail.setError(null);
        });

        editTextPhone.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) textInputLayoutPhone.setError(null);
        });
    }
}
