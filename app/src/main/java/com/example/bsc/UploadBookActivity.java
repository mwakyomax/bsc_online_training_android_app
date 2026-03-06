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

import java.util.List;

public class UploadBookActivity extends AppCompatActivity {

    private Spinner spinnerCourses;
    private EditText etBookName;
    private Button btnSelectBook, btnUploadBook;
    private Uri selectedBookUri;

    private final ActivityResultLauncher<String> selectBookLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    selectedBookUri = uri;
                    Toast.makeText(this, "Book selected: " + uri.getLastPathSegment(), Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_book);

        spinnerCourses = findViewById(R.id.spinnerCourses);
        etBookName = findViewById(R.id.etBookName);
        btnSelectBook = findViewById(R.id.buttonSelectBook);
        btnUploadBook = findViewById(R.id.buttonUploadBook);

        loadCoursesIntoSpinner();

        btnSelectBook.setOnClickListener(v -> selectBook());
        btnUploadBook.setOnClickListener(v -> uploadBook());
    }

    private void loadCoursesIntoSpinner() {
        List<String> courses = CourseData.getCourses(); // ✅ Static method
        if (courses.isEmpty()) {
            Toast.makeText(this, "No courses available", Toast.LENGTH_LONG).show();
            btnSelectBook.setEnabled(false);
            btnUploadBook.setEnabled(false);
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

    private void selectBook() {
        selectBookLauncher.launch("*/*");
    }

    private void uploadBook() {
        String bookName = etBookName.getText().toString().trim();
        String course = (String) spinnerCourses.getSelectedItem();

        if (bookName.isEmpty()) {
            etBookName.setError("Enter book name");
            etBookName.requestFocus();
            return;
        }

        if (selectedBookUri == null) {
            Toast.makeText(this, "Select a book first", Toast.LENGTH_SHORT).show();
            return;
        }

        // ✅ Simulate upload success
        Toast.makeText(this, "Book uploaded successfully ✅", Toast.LENGTH_LONG).show();

        // ✅ Clear inputs
        etBookName.setText("");
        selectedBookUri = null;
        spinnerCourses.setSelection(0);
    }
}
