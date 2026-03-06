package com.example.bsc;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Contact extends AppCompatActivity {

    Button btnCall;
    Button btnInstagram;
    Button btnFacebook;
    Button btnLocation;
    Button btnSendComment;
    EditText etComment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        btnCall = findViewById(R.id.btnCall);
        btnInstagram = findViewById(R.id.btnInstagram);
        btnFacebook = findViewById(R.id.btnFacebook);
        btnLocation = findViewById(R.id.btnLocation);
        btnSendComment = findViewById(R.id.btnSendComment);
        etComment = findViewById(R.id.etComment);

        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+255745994400"));
            startActivity(intent);
        });

        btnInstagram.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.instagram.com/reel/DM-w91mNIvL/?igsh=MWNqc2c5Y3E3ajJyMw==")
            );
            startActivity(intent);
        });

        btnFacebook.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.facebook.com/share/r/14XFeSH1cyW/")
            );
            startActivity(intent);
        });

        btnLocation.setOnClickListener(v -> {
            Uri gmmIntentUri = Uri.parse(
                    "geo:6.801414,39.093900?q=Mwenda+Online+Market+Dar+es+Salaam"
            );
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        });

        btnSendComment.setOnClickListener(v -> {
            String comment = etComment.getText().toString().trim();

            if (comment.isEmpty()) {
                Toast.makeText(this, "Please write a comment", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Comment sent. Thank you!", Toast.LENGTH_LONG).show();
                etComment.setText("");
            }
        });
    }
}
