package com.example.bsc;

import android.os.Bundle;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CourseDetailActivity extends AppCompatActivity {

    private TextView title, description;
    private RelativeLayout rootLayout; // container for background color

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_detail);

        // Initialize views
        rootLayout = findViewById(R.id.courseDetailRoot); // make sure your root layout has this ID
        title = findViewById(R.id.courseTitle);
        description = findViewById(R.id.courseDescription);

        // Get data from Intent
        String courseName = getIntent().getStringExtra("courseName");
        String courseDescription = getIntent().getStringExtra("courseDescription");

        title.setText(courseName);
        description.setText(courseDescription);

        // ✅ Set background color based on course
        int colorRes = getCourseColor(courseName);
        rootLayout.setBackgroundColor(getResources().getColor(colorRes));
    }

    // Same color mapping as CourseAdapter
    private int getCourseColor(String title) {
        switch (title) {
            case "Cyber Security":
                return R.color.cyber_security_color;
            case "Cloud Computing":
                return R.color.cloud_computing_color;
            case "IT Foundation":
                return R.color.it_foundation_color;
            case "Network Foundation":
                return R.color.network_foundation_color;
            case "Database Management":
                return R.color.database_color;
            case "Computer Maintenance":
                return R.color.computer_maintenance_color;
            default:
                return R.color.default_course_color;
        }
    }
}
