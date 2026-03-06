package com.example.bsc;

import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import java.util.Locale;

public class SettingsActivity extends AppCompatActivity {

    private Switch switchDarkMode;
    private Switch switchNotifications;
    private RadioButton radioEnglish;
    private RadioButton radioSwahili;

    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        prefs = getSharedPreferences("app_settings", MODE_PRIVATE);

        switchDarkMode = findViewById(R.id.switchDarkMode);
        switchNotifications = findViewById(R.id.switchNotifications);
        radioEnglish = findViewById(R.id.radioEnglish);
        radioSwahili = findViewById(R.id.radioSwahili);

        loadSettings();
        setupListeners();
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
}
