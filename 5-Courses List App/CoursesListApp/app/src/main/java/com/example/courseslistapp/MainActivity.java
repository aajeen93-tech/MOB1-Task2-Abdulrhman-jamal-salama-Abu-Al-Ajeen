package com.example.courseslistapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "theme_prefs";
    private static final String KEY_NIGHT_MODE = "is_night_mode";
    private static final String KEY_SCROLL_POSITION = "scroll_position";

    private GridLayoutManager layoutManager;
    private int savedScrollPosition = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean isNightMode = prefs.getBoolean(KEY_NIGHT_MODE, true);
        AppCompatDelegate.setDefaultNightMode(
                isNightMode ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            savedScrollPosition = savedInstanceState.getInt(KEY_SCROLL_POSITION, 0);
        }

        List<Course> courses = loadCourses();

        RecyclerView recyclerView = findViewById(R.id.coursesRecyclerView);
        layoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(new CourseAdapter(this, courses));
        recyclerView.setHasFixedSize(true);

        if (savedScrollPosition > 0) {
            recyclerView.post(() -> layoutManager.scrollToPositionWithOffset(savedScrollPosition, 0));
        }

        MaterialButton themeButton = findViewById(R.id.themeButton);
        themeButton.setOnClickListener(v -> {
            boolean currentNight = prefs.getBoolean(KEY_NIGHT_MODE, true);
            boolean nextNight = !currentNight;
            prefs.edit().putBoolean(KEY_NIGHT_MODE, nextNight).apply();
            AppCompatDelegate.setDefaultNightMode(
                    nextNight ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
            );
        });
    }

    private List<Course> loadCourses() {
        List<Course> list = new ArrayList<>();
        list.add(new Course(R.string.course_ai, 42, R.drawable.course_1, R.drawable.ic_course_grid));
        list.add(new Course(R.string.course_android, 36, R.drawable.course_2, R.drawable.ic_course_grid));
        list.add(new Course(R.string.course_web, 28, R.drawable.course_3, R.drawable.ic_course_grid));
        list.add(new Course(R.string.course_unity, 54, R.drawable.course_4, R.drawable.ic_course_grid));
        list.add(new Course(R.string.course_blender, 31, R.drawable.course_5, R.drawable.ic_course_grid));
        list.add(new Course(R.string.course_sql, 24, R.drawable.course_6, R.drawable.ic_course_grid));
        list.add(new Course(R.string.course_networks, 29, R.drawable.course_7, R.drawable.ic_course_grid));
        list.add(new Course(R.string.course_os, 33, R.drawable.course_8, R.drawable.ic_course_grid));
        list.add(new Course(R.string.course_ds, 40, R.drawable.course_9, R.drawable.ic_course_grid));
        list.add(new Course(R.string.course_uiux, 22, R.drawable.course_10, R.drawable.ic_course_grid));
        list.add(new Course(R.string.course_cloud, 27, R.drawable.course_11, R.drawable.ic_course_grid));
        list.add(new Course(R.string.course_photo, 19, R.drawable.course_12, R.drawable.ic_course_grid));
        return list;
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (layoutManager != null) {
            int pos = layoutManager.findFirstVisibleItemPosition();
            outState.putInt(KEY_SCROLL_POSITION, Math.max(pos, 0));
        }
    }
}