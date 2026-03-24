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

import com.example.bsc.database.DatabaseHelper;
import com.example.bsc.database.SessionManager;
import com.example.bsc.database.User;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class login extends AppCompatActivity {

    private TextInputEditText editTextEmail, editTextPassword;
    private TextInputLayout textInputLayoutEmail, textInputLayoutPassword;
    private Button buttonLogin;
    private TextView textViewForgotPassword, textViewSignUp;

    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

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
        editTextPassword = findViewById(R.id.editTextPassword);
        textInputLayoutEmail = findViewById(R.id.textInputLayoutEmail);
        textInputLayoutPassword = findViewById(R.id.textInputLayoutPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        textViewForgotPassword = findViewById(R.id.textViewForgotPassword);
        textViewSignUp = findViewById(R.id.textViewSignUp);
        
        databaseHelper = DatabaseHelper.getInstance(this);
        sessionManager = new SessionManager(this);
    }

    private void attemptLogin() {
        textInputLayoutEmail.setError(null);
        textInputLayoutPassword.setError(null);

        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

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

        if (TextUtils.isEmpty(password)) {
            textInputLayoutPassword.setError("Password is required");
            editTextPassword.requestFocus();
            return;
        }

        buttonLogin.setText("LOGGING IN...");
        buttonLogin.setEnabled(false);

        new android.os.Handler().postDelayed(() -> {
            User user = databaseHelper.getUserByEmailAndPassword(email, password);
            
            if (user != null) {
                sessionManager.createLoginSession(user);
                
                String roleMessage = user.isAdmin() ? "Admin" : "Student";
                Toast.makeText(this, "Login successful! Welcome " + roleMessage, Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(this, dashboard.class);
                intent.putExtra("email", user.getEmail());
                intent.putExtra("name", user.getName());
                intent.putExtra("role", user.getRole());
                intent.putExtra("isAdmin", user.isAdmin());

                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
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

        editTextPassword.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) textInputLayoutPassword.setError(null);
        });
    }
}
