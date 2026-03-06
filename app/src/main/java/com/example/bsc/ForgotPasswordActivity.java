package com.example.bsc;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ForgotPasswordActivity extends AppCompatActivity {

    private TextInputEditText editTextEmail;
    private TextInputLayout textInputLayoutEmail;
    private Button buttonResetPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        editTextEmail = findViewById(R.id.editTextEmail);
        textInputLayoutEmail = findViewById(R.id.textInputLayoutEmail);
        buttonResetPassword = findViewById(R.id.buttonResetPassword);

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

        String phone = editTextEmail.getText() != null
                ? editTextEmail.getText().toString().trim()
                : "";

        if (TextUtils.isEmpty(phone)) {
            textInputLayoutEmail.setError("Phone number is required");
            editTextEmail.requestFocus();
            return;
        }

        if (phone.length() < 10 || phone.length() > 10) {
            textInputLayoutEmail.setError("Enter a valid phone number");
            editTextEmail.requestFocus();
            return;
        }

        buttonResetPassword.setText("SENDING...");
        buttonResetPassword.setEnabled(false);

        new Handler().postDelayed(() -> {
            Toast.makeText(
                    ForgotPasswordActivity.this,
                    "Recovery details sent to " + phone,
                    Toast.LENGTH_LONG
            ).show();

            buttonResetPassword.setText("RESET EMAIL");
            buttonResetPassword.setEnabled(true);

            finish();
        }, 1500);
    }
}
