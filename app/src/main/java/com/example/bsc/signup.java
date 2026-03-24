package com.example.bsc;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bsc.database.DatabaseHelper;
import com.example.bsc.database.User;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class signup extends AppCompatActivity {

    private TextInputEditText editTextName;
    private TextInputEditText editTextEmail;
    private TextInputEditText editTextPhone;
    private TextInputEditText editTextPassword;
    private TextInputEditText editTextConfirmPassword;

    private TextInputLayout textInputLayoutName;
    private TextInputLayout textInputLayoutEmail;
    private TextInputLayout textInputLayoutPhone;
    private TextInputLayout textInputLayoutPassword;
    private TextInputLayout textInputLayoutConfirmPassword;

    private RadioGroup radioGroupRole;
    private RadioButton radioStudent, radioAdmin;

    private Button buttonSave;
    private TextView textViewLogin;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        initializeViews();

        buttonSave.setOnClickListener(v -> attemptSignUp());
        textViewLogin.setOnClickListener(v -> navigateToLogin());

        setupTextChangeListeners();

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                navigateToLogin();
            }
        });
    }

    private void initializeViews() {
        editTextName = findViewById(R.id.editTextName);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextPassword = findViewById(R.id.editTextPassword);
        editTextConfirmPassword = findViewById(R.id.editTextConfirmPassword);

        textInputLayoutName = findViewById(R.id.textInputLayoutName);
        textInputLayoutEmail = findViewById(R.id.textInputLayoutEmail);
        textInputLayoutPhone = findViewById(R.id.textInputLayoutPhone);
        textInputLayoutPassword = findViewById(R.id.textInputLayoutPassword);
        textInputLayoutConfirmPassword = findViewById(R.id.textInputLayoutConfirmPassword);

        radioGroupRole = findViewById(R.id.radioGroupRole);
        radioStudent = findViewById(R.id.radioStudent);
        radioAdmin = findViewById(R.id.radioAdmin);

        buttonSave = findViewById(R.id.buttonSave);
        textViewLogin = findViewById(R.id.textViewLogin);

        databaseHelper = DatabaseHelper.getInstance(this);
    }

    private void attemptSignUp() {
        resetAllErrors();

        String name = editTextName.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String phone = editTextPhone.getText().toString().trim();
        String password = editTextPassword.getText().toString();
        String confirmPassword = editTextConfirmPassword.getText().toString();

        boolean isValid = true;

        if (TextUtils.isEmpty(name)) {
            textInputLayoutName.setError("Name is required");
            editTextName.requestFocus();
            isValid = false;
        }

        if (TextUtils.isEmpty(email)) {
            textInputLayoutEmail.setError("Email is required");
            if (isValid) editTextEmail.requestFocus();
            isValid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            textInputLayoutEmail.setError("Enter a valid email address");
            if (isValid) editTextEmail.requestFocus();
            isValid = false;
        }

        if (TextUtils.isEmpty(phone)) {
            textInputLayoutPhone.setError("Phone number is required");
            if (isValid) editTextPhone.requestFocus();
            isValid = false;
        } else if (phone.length() < 10) {
            textInputLayoutPhone.setError("Enter a valid phone number (at least 10 digits)");
            if (isValid) editTextPhone.requestFocus();
            isValid = false;
        }

        if (TextUtils.isEmpty(password)) {
            textInputLayoutPassword.setError("Password is required");
            if (isValid) editTextPassword.requestFocus();
            isValid = false;
        } else if (password.length() < 6) {
            textInputLayoutPassword.setError("Password must be at least 6 characters");
            if (isValid) editTextPassword.requestFocus();
            isValid = false;
        }

        if (TextUtils.isEmpty(confirmPassword)) {
            textInputLayoutConfirmPassword.setError("Please confirm your password");
            if (isValid) editTextConfirmPassword.requestFocus();
            isValid = false;
        } else if (!password.equals(confirmPassword)) {
            textInputLayoutConfirmPassword.setError("Passwords do not match");
            if (isValid) editTextConfirmPassword.requestFocus();
            isValid = false;
        }

        if (!isValid) return;

        if (databaseHelper.checkEmailExists(email)) {
            textInputLayoutEmail.setError("Email already registered");
            editTextEmail.requestFocus();
            return;
        }

        if (databaseHelper.checkPhoneExists(phone)) {
            textInputLayoutPhone.setError("Phone number already registered");
            editTextPhone.requestFocus();
            return;
        }

        String role = radioStudent.isChecked() ? User.ROLE_STUDENT : User.ROLE_ADMIN;

        buttonSave.setText("CREATING ACCOUNT...");
        buttonSave.setEnabled(false);

        new android.os.Handler().postDelayed(() -> {
            User newUser = new User(name, email, phone, password, role);
            long userId = databaseHelper.insertUser(newUser);

            if (userId > 0) {
                Toast.makeText(signup.this, "Account created successfully!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(signup.this, login.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(signup.this, "Failed to create account. Please try again.", Toast.LENGTH_SHORT).show();
            }

            buttonSave.setText("CREATE ACCOUNT");
            buttonSave.setEnabled(true);
        }, 2000);
    }

    private void resetAllErrors() {
        textInputLayoutName.setError(null);
        textInputLayoutEmail.setError(null);
        textInputLayoutPhone.setError(null);
        textInputLayoutPassword.setError(null);
        textInputLayoutConfirmPassword.setError(null);
    }

    private void navigateToLogin() {
        Intent intent = new Intent(signup.this, login.class);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    private void setupTextChangeListeners() {
        View.OnFocusChangeListener focusListener = (v, hasFocus) -> {
            if (hasFocus) {
                if (v == editTextName) textInputLayoutName.setError(null);
                else if (v == editTextEmail) textInputLayoutEmail.setError(null);
                else if (v == editTextPhone) textInputLayoutPhone.setError(null);
                else if (v == editTextPassword) textInputLayoutPassword.setError(null);
                else if (v == editTextConfirmPassword)
                    textInputLayoutConfirmPassword.setError(null);
            }
        };

        editTextName.setOnFocusChangeListener(focusListener);
        editTextEmail.setOnFocusChangeListener(focusListener);
        editTextPhone.setOnFocusChangeListener(focusListener);
        editTextPassword.setOnFocusChangeListener(focusListener);
        editTextConfirmPassword.setOnFocusChangeListener(focusListener);
    }
}
