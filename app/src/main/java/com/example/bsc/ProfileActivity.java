package com.example.bsc;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private TextView textEmail, textPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        textEmail = findViewById(R.id.textEmail);
        textPhone = findViewById(R.id.textPhone);

        String email = getIntent().getStringExtra("email");
        String phone = getIntent().getStringExtra("phone");

        textEmail.setText(email != null ? email : "N/A");
        textPhone.setText(phone != null ? phone : "N/A");
    }
}
