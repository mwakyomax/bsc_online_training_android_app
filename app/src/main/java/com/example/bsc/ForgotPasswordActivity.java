package com.example.bsc;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bsc.database.DatabaseHelper;
import com.example.bsc.database.User;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ForgotPasswordActivity extends AppCompatActivity {

    private TextInputEditText editTextEmail;
    private TextInputLayout textInputLayoutEmail;
    private Button buttonResetPassword;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        editTextEmail = findViewById(R.id.editTextEmail);
        textInputLayoutEmail = findViewById(R.id.textInputLayoutEmail);
        buttonResetPassword = findViewById(R.id.buttonResetPassword);

        databaseHelper = DatabaseHelper.getInstance(this);

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
            }
        });

        buttonResetPassword.setOnClickListener(v -> attemptReset());
    }

    private void attemptReset() {
        textInputLayoutEmail.setError(null);

        String email = editTextEmail.getText() != null
                ? editTextEmail.getText().toString().trim()
                : "";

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

        User user = databaseHelper.getUserByEmail(email);
        if (user == null) {
            textInputLayoutEmail.setError("Email not found");
            editTextEmail.requestFocus();
            return;
        }

        buttonResetPassword.setText("PROCESSING...");
        buttonResetPassword.setEnabled(false);

        new Handler().postDelayed(() -> {
            String newPassword = generateTemporaryPassword();
            boolean updated = databaseHelper.updatePassword(email, newPassword);

            if (updated) {
                Toast.makeText(
                        ForgotPasswordActivity.this,
                        "Password reset successful! New password: " + newPassword + "\nPlease login and change your password.",
                        Toast.LENGTH_LONG
                ).show();

                Intent intent = new Intent(ForgotPasswordActivity.this, login.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(
                        ForgotPasswordActivity.this,
                        "Failed to reset password. Please try again.",
                        Toast.LENGTH_SHORT
                ).show();
                buttonResetPassword.setText("RESET PASSWORD");
                buttonResetPassword.setEnabled(true);
            }
        }, 1500);
    }

    private String generateTemporaryPassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            int randomIndex = (int) (Math.random() * chars.length());
            password.append(chars.charAt(randomIndex));
        }
        return password.toString();
    }
}
