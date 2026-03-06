package com.example.bsc;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private Context context;
    private List<Course> courseList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public CourseAdapter(Context context, List<Course> courseList) {
        this.context = context;
        this.courseList = courseList;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courseList.get(position);

        holder.courseTitle.setText(course.getTitle());
        holder.courseDescription.setText(course.getDescription());
        holder.courseImage.setImageResource(course.getImageResource());

        // ✅ Set card background color based on course
        holder.cardView.setCardBackgroundColor(
                ContextCompat.getColor(context, getCourseColor(course.getTitle()))
        );

        holder.cardView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(position);
            Toast.makeText(context, "Opening: " + course.getTitle(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }

    // ✅ Return color for each course
    private int getCourseColor(String courseTitle) {
        switch (courseTitle) {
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

    static class CourseViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView courseImage;
        TextView courseTitle, courseDescription;

        CourseViewHolder(View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            courseImage = itemView.findViewById(R.id.courseImage);
            courseTitle = itemView.findViewById(R.id.courseTitle);
            courseDescription = itemView.findViewById(R.id.courseDescription);
        }
    }
}
