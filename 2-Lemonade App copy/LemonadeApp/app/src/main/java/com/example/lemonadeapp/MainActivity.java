package com.example.lemonadeapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.button.MaterialButton;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final int STAGE_SELECT = 1;
    private static final int STAGE_SQUEEZE = 2;
    private static final int STAGE_DRINK = 3;
    private static final int STAGE_RESTART = 4;

    private static final String KEY_STAGE = "stage";
    private static final String KEY_SQUEEZE_COUNT = "squeeze_count";

    private int stage = STAGE_SELECT;
    private int squeezeCount = -1;

    private TextView instructionText;
    private ImageView lemonImage;
    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        instructionText = findViewById(R.id.instructionText);
        lemonImage = findViewById(R.id.lemonImage);
        random = new Random();

        if (savedInstanceState != null) {
            stage = savedInstanceState.getInt(KEY_STAGE, STAGE_SELECT);
            squeezeCount = savedInstanceState.getInt(KEY_SQUEEZE_COUNT, -1);
        }

        lemonImage.setOnClickListener(v -> handleStageClick());

        MaterialButton themeButton = findViewById(R.id.themeButton);
        themeButton.setOnClickListener(v -> {
            int currentMode = AppCompatDelegate.getDefaultNightMode();
            if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            }
        });

        renderStage();
    }

    private void handleStageClick() {
        switch (stage) {
            case STAGE_SELECT:
                stage = STAGE_SQUEEZE;
                squeezeCount = random.nextInt(4) + 2; // 2 to 5 taps
                break;

            case STAGE_SQUEEZE:
                squeezeCount--;
                if (squeezeCount <= 0) {
                    stage = STAGE_DRINK;
                }
                break;

            case STAGE_DRINK:
                stage = STAGE_RESTART;
                squeezeCount = -1;
                break;

            case STAGE_RESTART:
                stage = STAGE_SELECT;
                break;
        }
        renderStage();
    }

    private void renderStage() {
        switch (stage) {
            case STAGE_SELECT:
                instructionText.setText(R.string.lemon_select);
                lemonImage.setImageResource(R.drawable.lemon_tree);
                break;

            case STAGE_SQUEEZE:
                instructionText.setText(R.string.lemon_squeeze);
                lemonImage.setImageResource(R.drawable.lemon_drink);
                break;

            case STAGE_DRINK:
                instructionText.setText(R.string.lemon_drink);
                lemonImage.setImageResource(R.drawable.lemon_restart);
                break;

            case STAGE_RESTART:
                instructionText.setText(R.string.lemon_restart);
                lemonImage.setImageResource(R.drawable.lemon_restart);
                break;
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_STAGE, stage);
        outState.putInt(KEY_SQUEEZE_COUNT, squeezeCount);
    }
}