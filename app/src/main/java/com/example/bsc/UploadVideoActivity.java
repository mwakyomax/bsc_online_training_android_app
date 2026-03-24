package com.example.bsc;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bsc.database.CourseContent;
import com.example.bsc.database.DatabaseHelper;
import com.example.bsc.database.SessionManager;

import java.util.List;

public class UploadVideoActivity extends AppCompatActivity {

    private Spinner spinnerCourses;
    private EditText etVideoName;
    private Button btnSelectVideo, btnUploadVideo;
    private Uri selectedVideoUri;

    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    private final ActivityResultLauncher<String> selectVideoLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    selectedVideoUri = uri;
                    Toast.makeText(this, "Video selected: " + uri.getLastPathSegment(), Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_video);

        spinnerCourses = findViewById(R.id.spinnerCourses);
        etVideoName = findViewById(R.id.etVideoName);
        btnSelectVideo = findViewById(R.id.buttonSelectVideo);
        btnUploadVideo = findViewById(R.id.buttonUploadVideo);

        loadCoursesIntoSpinner();

        btnSelectVideo.setOnClickListener(v -> selectVideo());
        btnUploadVideo.setOnClickListener(v -> uploadVideo());
    }

    private void loadCoursesIntoSpinner() {
        List<String> courses = CourseData.getCourses(); // ✅ Static method
        if (courses.isEmpty()) {
            Toast.makeText(this, "No courses available", Toast.LENGTH_LONG).show();
            btnSelectVideo.setEnabled(false);
            btnUploadVideo.setEnabled(false);
            return;
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                courses
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCourses.setAdapter(adapter);
    }

    private void selectVideo() {
        selectVideoLauncher.launch("video/*"); // Only video files
    }

    private void uploadVideo() {
        String videoName = etVideoName.getText().toString().trim();
        String course = (String) spinnerCourses.getSelectedItem();

        if (videoName.isEmpty()) {
            if (selectedVideoUri != null) {
                videoName = selectedVideoUri.getLastPathSegment();
            } else {
                etVideoName.setError("Enter video name");
                etVideoName.requestFocus();
                return;
            }
        }

        if (selectedVideoUri == null) {
            Toast.makeText(this, "Select a video first", Toast.LENGTH_SHORT).show();
            return;
        }

        // ✅ Simulate upload success
        Toast.makeText(this, "Video uploaded successfully ✅", Toast.LENGTH_LONG).show();

        // ✅ Clear inputs
        etVideoName.setText("");
        selectedVideoUri = null;
        spinnerCourses.setSelection(0);
    }
}
