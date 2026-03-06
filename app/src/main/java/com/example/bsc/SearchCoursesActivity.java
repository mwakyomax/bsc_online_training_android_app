package com.example.bsc;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class SearchCoursesActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private RecyclerView recyclerViewCourses;
    private BottomNavigationView bottomNavigationView;
    private EditText editTextSearch;

    private List<Course> courseList;
    private List<Course> filteredList;
    private CourseAdapter courseAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_courses);

        toolbar = findViewById(R.id.toolbarSearch);
        recyclerViewCourses = findViewById(R.id.recyclerViewCourses);
        bottomNavigationView = findViewById(R.id.bottomNavigationViewSearch);
        editTextSearch = findViewById(R.id.editTextSearch);

        setupToolbar();
        setupCourseList();
        setupSearch();
        setupBottomNavigation();
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Discover Courses");
        }
    }

    private void setupCourseList() {
        courseList = new ArrayList<>();

        courseList.add(new Course("Cyber Security", R.drawable.books,
                "Learn about network security, encryption, and threat prevention."));
        courseList.add(new Course("Cloud Computing", R.drawable.books,
                "Master cloud platforms like AWS, Azure, and Google Cloud."));
        courseList.add(new Course("IT Foundation", R.drawable.books,
                "Basic IT concepts, hardware, and software fundamentals."));
        courseList.add(new Course("Network Foundation", R.drawable.books,
                "Understanding networking protocols and infrastructure."));
        courseList.add(new Course("Database Management", R.drawable.books,
                "SQL, NoSQL, and database design principles."));
        courseList.add(new Course("Computer Maintenance", R.drawable.books,
                "Hardware troubleshooting and system maintenance."));

        filteredList = new ArrayList<>(courseList);

        recyclerViewCourses.setLayoutManager(new GridLayoutManager(this, 2));
        courseAdapter = new CourseAdapter(this, filteredList);
        recyclerViewCourses.setAdapter(courseAdapter);

        courseAdapter.setOnItemClickListener(position -> {
            Course course = filteredList.get(position);
            Intent intent = new Intent(this, CourseDetailActivity.class);
            intent.putExtra("courseName", course.getTitle());
            intent.putExtra("courseDescription", course.getDescription());
            startActivity(intent);
        });
    }

    private void setupSearch() {
        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterCourses(s.toString());
            }

            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void filterCourses(String query) {
        filteredList.clear();

        if (query.isEmpty()) {
            filteredList.addAll(courseList);
        } else {
            for (Course course : courseList) {
                if (course.getTitle().toLowerCase().contains(query.toLowerCase()) ||
                        course.getDescription().toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(course);
                }
            }
        }
        courseAdapter.notifyDataSetChanged();
    }

    private void setupBottomNavigation() {
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                startActivity(new Intent(this, dashboard.class));
                return true;

            } else if (itemId == R.id.nav_courses) {
                startActivity(new Intent(this, CoursesActivity.class));
                return true;

            } else if (itemId == R.id.nav_search) {
                return true;

            } else if (itemId == R.id.nav_contact) {
                startActivity(new Intent(this, Contact.class));
                return true;
            }
            return false;
        });

        bottomNavigationView.setSelectedItemId(R.id.nav_search);
    }
}
