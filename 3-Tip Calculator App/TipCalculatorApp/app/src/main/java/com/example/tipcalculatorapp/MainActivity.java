package com.example.tipcalculatorapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_TIP_RESULT = "tip_result";

    private TextInputEditText billEditText;
    private TextInputEditText tipPercentEditText;
    private SwitchMaterial roundUpSwitch;
    private TextView tipResultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billEditText = findViewById(R.id.billEditText);
        tipPercentEditText = findViewById(R.id.tipPercentEditText);
        roundUpSwitch = findViewById(R.id.roundUpSwitch);
        tipResultText = findViewById(R.id.tipResultText);

        TextWatcher liveWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) { }
        };

        billEditText.addTextChangedListener(liveWatcher);
        tipPercentEditText.addTextChangedListener(liveWatcher);

        roundUpSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());

        MaterialButton themeButton = findViewById(R.id.themeButton);
        themeButton.setOnClickListener(v -> {
            int currentMode = AppCompatDelegate.getDefaultNightMode();
            if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            }
        });

        if (savedInstanceState != null) {
            tipResultText.setText(savedInstanceState.getString(KEY_TIP_RESULT));
        }
        calculateTip();
    }

    private void calculateTip() {
        double bill = parseDoubleSafe(billEditText.getText());
        double tipPercent = parseDoubleSafe(tipPercentEditText.getText());

        if (bill <= 0.0) {
            tipResultText.setText(getString(R.string.tip_amount, "$0.00"));
            return;
        }

        double tip = bill * (tipPercent / 100.0);
        if (roundUpSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }

        String formattedTip = String.format(Locale.US, "$%.2f", tip);
        tipResultText.setText(getString(R.string.tip_amount, formattedTip));
    }

    private double parseDoubleSafe(Editable editable) {
        if (editable == null) {
            return 0.0;
        }
        String raw = editable.toString().trim();
        if (raw.isEmpty() || raw.equals(".")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(raw);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_TIP_RESULT, tipResultText.getText().toString());
    }
}