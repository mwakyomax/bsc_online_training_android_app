package com.example.bsc;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bsc.database.SessionManager;
import com.example.bsc.database.User;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

public class dashboard extends AppCompatActivity {

    private Toolbar toolbar;
    private LinearLayout adminSection;
    private Button buttonUploadVideo, buttonUploadBook;
    private RecyclerView recyclerViewCourses;
    private BottomNavigationView bottomNavigationView;

    private boolean isAdmin = false;
    private List<Course> courseList;
    private CourseAdapter adapter;

    private SessionManager sessionManager;
    private User currentUser;

    // ✅ Added fields to store logged-in user info
    private String userEmail;
    private String userPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        sessionManager = new SessionManager(this);
        
        // Check if user is logged in
        if (!sessionManager.isLoggedIn()) {
            startActivity(new Intent(this, login.class));
            finish();
            return;
        }

        currentUser = sessionManager.getLoggedInUser();
        isAdmin = currentUser != null && currentUser.isAdmin();

        // Get user info from session or intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            userEmail = extras.getString("email", currentUser != null ? currentUser.getEmail() : "");
            userPhone = extras.getString("phone", currentUser != null ? currentUser.getPhone() : "");
        } else if (currentUser != null) {
            userEmail = currentUser.getEmail();
            userPhone = currentUser.getPhone();
        }

        initViews();
        setupToolbar();
        setupAdminSection();
        setupCourses();
        setupButtons();
        setupBottomNav();
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        adminSection = findViewById(R.id.adminSection);
        buttonUploadVideo = findViewById(R.id.buttonUploadVideo);
        buttonUploadBook = findViewById(R.id.buttonUploadBook);
        recyclerViewCourses = findViewById(R.id.recyclerViewCourses);
        bottomNavigationView = findViewById(R.id.bottomNavigationView);
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("BSC Dashboard");
    }

    private void setupAdminSection() {
        adminSection.setVisibility(isAdmin ? View.VISIBLE : View.GONE);
    }

    private void setupCourses() {
        courseList = CourseData.getCourseList(); // ✅ Ensure CourseData has getCourseList()

        recyclerViewCourses.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new CourseAdapter(this, courseList);
        recyclerViewCourses.setAdapter(adapter);

        adapter.setOnItemClickListener(position -> {
            Course course = courseList.get(position);
            Intent intent = new Intent(this, CourseDetailActivity.class);
            intent.putExtra("courseName", course.getTitle());
            intent.putExtra("courseDescription", course.getDescription());
            startActivity(intent);
        });
    }

    private void setupButtons() {
        buttonUploadVideo.setOnClickListener(v ->
                startActivity(new Intent(this, UploadVideoActivity.class)));

        buttonUploadBook.setOnClickListener(v ->
                startActivity(new Intent(this, UploadBookActivity.class)));
    }

    private void setupBottomNav() {
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) return true;

            if (id == R.id.nav_courses) {
                startActivity(new Intent(this, CoursesActivity.class));
                return true;
            }

            if (id == R.id.nav_search) {
                startActivity(new Intent(this, SearchCoursesActivity.class));
                return true;
            }

            if (id == R.id.nav_contact) {
                startActivity(new Intent(this, Contact.class));
                return true;
            }

            return false;
        });

        bottomNavigationView.setSelectedItemId(R.id.nav_home);
    }

    // ---------------- MENU ----------------
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.dashboard_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.menu_profile) {
            // ✅ Pass user info to ProfileActivity
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra("email", userEmail);
            intent.putExtra("phone", userPhone);
            startActivity(intent);
            return true;
        }

        if (item.getItemId() == R.id.menu_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        }

        if (item.getItemId() == R.id.menu_logout) {
            logout();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void logout() {
        sessionManager.logout();
        Intent intent = new Intent(this, login.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
    }
}
