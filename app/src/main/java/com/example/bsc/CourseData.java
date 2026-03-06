package com.example.bsc;

import java.util.ArrayList;
import java.util.List;

public class CourseData {

    // Return just the course names (for UploadBook / UploadVideo)
    public static List<String> getCourses() {
        List<String> names = new ArrayList<>();
        names.add("Cyber Security");
        names.add("Cloud Computing");
        names.add("IT Foundation");
        names.add("Network Foundation");
        names.add("Database Management");
        names.add("Computer Maintenance");
        return names;
    }

    // ✅ Return full Course objects (for dashboard, RecyclerView)
    public static List<Course> getCourseList() {
        List<Course> courses = new ArrayList<>();

        courses.add(new Course(
                "Cyber Security",
                R.drawable.books,
                "Learn about network security, encryption, and threat prevention."
        ));
        courses.add(new Course(
                "Cloud Computing",
                R.drawable.books,
                "Master cloud platforms like AWS, Azure, and Google Cloud."
        ));
        courses.add(new Course(
                "IT Foundation",
                R.drawable.books,
                "Basic IT concepts, hardware, and software fundamentals."
        ));
        courses.add(new Course(
                "Network Foundation",
                R.drawable.books,
                "Understanding networking protocols and infrastructure."
        ));
        courses.add(new Course(
                "Database Management",
                R.drawable.books,
                "SQL, NoSQL, and database design principles."
        ));
        courses.add(new Course(
                "Computer Maintenance",
                R.drawable.books,
                "Hardware troubleshooting and system maintenance."
        ));

        return courses;
    }
}
