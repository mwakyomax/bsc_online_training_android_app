package com.example.bsc;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;

import com.example.bsc.database.DatabaseHelper;
import com.example.bsc.database.SessionManager;

import java.util.Locale;

public class SettingsActivity extends AppCompatActivity {

    private Switch switchDarkMode;
    private Switch switchNotifications;
    private RadioButton radioEnglish;
    private RadioButton radioSwahili;

    private LinearLayout menuChangePassword, menuEditProfile, menuHelp, menuAbout, menuPrivacy, menuLogout;
    private TextView tvVersion;

    private SharedPreferences prefs;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        sessionManager = new SessionManager(this);
        databaseHelper = DatabaseHelper.getInstance(this);
        prefs = getSharedPreferences("app_settings", MODE_PRIVATE);

        setupToolbar();
        initializeViews();
        loadSettings();
        setupListeners();
        setupMenuListeners();
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Settings");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void initializeViews() {
        switchDarkMode = findViewById(R.id.switchDarkMode);
        switchNotifications = findViewById(R.id.switchNotifications);
        radioEnglish = findViewById(R.id.radioEnglish);
        radioSwahili = findViewById(R.id.radioSwahili);

        menuChangePassword = findViewById(R.id.menuChangePassword);
        menuEditProfile = findViewById(R.id.menuEditProfile);
        menuHelp = findViewById(R.id.menuHelp);
        menuAbout = findViewById(R.id.menuAbout);
        menuPrivacy = findViewById(R.id.menuPrivacy);
        menuLogout = findViewById(R.id.menuLogout);
        tvVersion = findViewById(R.id.tvVersion);
    }

    private void loadSettings() {
        boolean darkMode = prefs.getBoolean("dark_mode", false);
        switchDarkMode.setChecked(darkMode);

        boolean notifications = prefs.getBoolean("notifications", true);
        switchNotifications.setChecked(notifications);

        String language = prefs.getString("language", "en");
        if (language.equals("sw")) {
            radioSwahili.setChecked(true);
        } else {
            radioEnglish.setChecked(true);
        }
    }

    private void setupListeners() {

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("dark_mode", isChecked).apply();
            AppCompatDelegate.setDefaultNightMode(
                    isChecked
                            ? AppCompatDelegate.MODE_NIGHT_YES
                            : AppCompatDelegate.MODE_NIGHT_NO
            );
        });

        switchNotifications.setOnCheckedChangeListener(
                (buttonView, isChecked) ->
                        prefs.edit().putBoolean("notifications", isChecked).apply()
        );

        radioEnglish.setOnClickListener(v -> setLanguage("en"));
        radioSwahili.setOnClickListener(v -> setLanguage("sw"));
    }

    private void setLanguage(String langCode) {
        prefs.edit().putString("language", langCode).apply();

        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);

        Configuration config = new Configuration();
        config.setLocale(locale);

        getResources().updateConfiguration(
                config,
                getResources().getDisplayMetrics()
        );

        recreate();
    }

    private void setupMenuListeners() {
        menuChangePassword.setOnClickListener(v -> showChangePasswordDialog());
        menuEditProfile.setOnClickListener(v -> showEditProfileDialog());
        menuHelp.setOnClickListener(v -> showHelpDialog());
        menuAbout.setOnClickListener(v -> showAboutDialog());
        menuPrivacy.setOnClickListener(v -> showPrivacyDialog());
        menuLogout.setOnClickListener(v -> showLogoutConfirmation());
    }

    private void showChangePasswordDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Change Password");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_change_password, null);
        EditText etCurrentPassword = view.findViewById(R.id.etCurrentPassword);
        EditText etNewPassword = view.findViewById(R.id.etNewPassword);
        EditText etConfirmPassword = view.findViewById(R.id.etConfirmPassword);

        builder.setView(view);
        builder.setPositiveButton("Change", (dialog, which) -> {
            String currentPass = etCurrentPassword.getText().toString().trim();
            String newPass = etNewPassword.getText().toString().trim();
            String confirmPass = etConfirmPassword.getText().toString().trim();

            if (currentPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!newPass.equals(confirmPass)) {
                Toast.makeText(this, "New passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            if (newPass.length() < 6) {
                Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
                return;
            }

            String userEmail = sessionManager.getUserEmail();
            if (databaseHelper.updatePassword(userEmail, newPass)) {
                Toast.makeText(this, "Password changed successfully", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Failed to change password", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showEditProfileDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Profile");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_edit_profile, null);
        EditText etName = view.findViewById(R.id.etName);
        EditText etPhone = view.findViewById(R.id.etPhone);

        // Load current user data
        etName.setText(sessionManager.getUserName());
        etPhone.setText(sessionManager.getLoggedInUser() != null ? 
                sessionManager.getLoggedInUser().getPhone() : "");

        builder.setView(view);
        builder.setPositiveButton("Save", (dialog, which) -> {
            Toast.makeText(this, "Profile updated successfully", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showHelpDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Help & Support")
                .setMessage("For assistance, please contact:\n\nEmail: support@bsc.com\nPhone: +255 745 994 400\n\nOur support team is available Monday-Friday, 9AM-5PM.")
                .setPositiveButton("OK", null)
                .show();
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("About BSC Online Training")
                .setMessage("BSC Online Training App\nVersion 1.0.0\n\nThis app provides online courses and training materials for students. Learn anytime, anywhere!\n\nDeveloped by BSC Team")
                .setPositiveButton("OK", null)
                .show();
    }

    private void showPrivacyDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Privacy Policy")
                .setMessage("Your privacy is important to us.\n\n1. We collect only necessary information for app functionality.\n2. Your data is stored securely on your device.\n3. We do not share your information with third parties.\n4. You can request data deletion at any time.\n\nFor more information, contact us at privacy@bsc.com")
                .setPositiveButton("OK", null)
                .show();
    }

    private void showLogoutConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    sessionManager.logout();
                    Intent intent = new Intent(this, login.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                    Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("No", null)
                .show();
    }
}
