package com.example.bsc;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class CoursesActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private RecyclerView recyclerViewCourses;
    private BottomNavigationView bottomNavigationView;

    private List<Course> courseList;
    private CourseAdapter courseAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses);

        toolbar = findViewById(R.id.toolbarCourses);
        recyclerViewCourses = findViewById(R.id.recyclerViewCourses);
        bottomNavigationView = findViewById(R.id.bottomNavigationViewCourses);

        setupToolbar();
        setupCourseList();
        setupBottomNavigation();
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("All Courses");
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

        recyclerViewCourses.setLayoutManager(new GridLayoutManager(this, 2));
        courseAdapter = new CourseAdapter(this, courseList);
        recyclerViewCourses.setAdapter(courseAdapter);

        courseAdapter.setOnItemClickListener(position -> {
            Course course = courseList.get(position);
            Intent intent = new Intent(this, CourseDetailActivity.class);
            intent.putExtra("courseName", course.getTitle());
            intent.putExtra("courseDescription", course.getDescription());
            startActivity(intent);
        });
    }

    private void setupBottomNavigation() {
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                startActivity(new Intent(this, dashboard.class));
                return true;

            } else if (itemId == R.id.nav_courses) {
                return true;

            } else if (itemId == R.id.nav_search) {
                Toast.makeText(this, "Search clicked", Toast.LENGTH_SHORT).show();
                return true;

            } else if (itemId == R.id.nav_contact) {
                startActivity(new Intent(this, Contact.class));
                return true;
            }

            return false;
        });

        bottomNavigationView.setSelectedItemId(R.id.nav_courses);
    }
}
