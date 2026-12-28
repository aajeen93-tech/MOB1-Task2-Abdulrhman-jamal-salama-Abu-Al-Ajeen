package com.example.courseslistapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private final Context context;
    private final List<Course> dataset;

    public CourseAdapter(Context context, List<Course> dataset) {
        this.context = context;
        this.dataset = dataset;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = dataset.get(position);
        holder.courseImage.setImageResource(course.getImageResourceId());
        holder.courseIcon.setImageResource(course.getIconResourceId());
        holder.courseTitle.setText(context.getString(course.getTitleResourceId()));
        holder.lessonsCountText.setText(String.valueOf(course.getLessonsCount()));
    }

    @Override
    public int getItemCount() {
        return dataset.size();
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        public final ImageView courseImage;
        public final ImageView courseIcon;
        public final TextView courseTitle;
        public final TextView lessonsCountText;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            courseImage = itemView.findViewById(R.id.courseImage);
            courseIcon = itemView.findViewById(R.id.courseIcon);
            courseTitle = itemView.findViewById(R.id.courseTitle);
            lessonsCountText = itemView.findViewById(R.id.lessonsCountText);
        }
    }
}