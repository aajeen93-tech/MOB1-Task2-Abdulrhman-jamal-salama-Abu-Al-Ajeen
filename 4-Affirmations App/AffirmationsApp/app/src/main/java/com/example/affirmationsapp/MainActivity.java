package com.example.affirmationsapp;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_SCROLL_POSITION = "scroll_position";

    private RecyclerView recyclerView;
    private LinearLayoutManager layoutManager;
    private int savedScrollPosition = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            savedScrollPosition = savedInstanceState.getInt(KEY_SCROLL_POSITION, 0);
        }

        List<Affirmation> affirmations = loadAffirmations();

        recyclerView = findViewById(R.id.affirmationsRecyclerView);
        layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(new AffirmationAdapter(this, affirmations));
        recyclerView.setHasFixedSize(true);

        if (savedScrollPosition > 0) {
            recyclerView.post(() -> layoutManager.scrollToPositionWithOffset(savedScrollPosition, 0));
        }

        MaterialButton themeButton = findViewById(R.id.themeButton);
        themeButton.setOnClickListener(v -> {
            int currentMode = AppCompatDelegate.getDefaultNightMode();
            if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            }
        });
    }

    private List<Affirmation> loadAffirmations() {
        List<Affirmation> list = new ArrayList<>();
        list.add(new Affirmation(R.string.affirmation_1, R.drawable.affirmation_1));
        list.add(new Affirmation(R.string.affirmation_2, R.drawable.affirmation_2));
        list.add(new Affirmation(R.string.affirmation_3, R.drawable.affirmation_3));
        list.add(new Affirmation(R.string.affirmation_4, R.drawable.affirmation_4));
        list.add(new Affirmation(R.string.affirmation_5, R.drawable.affirmation_5));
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