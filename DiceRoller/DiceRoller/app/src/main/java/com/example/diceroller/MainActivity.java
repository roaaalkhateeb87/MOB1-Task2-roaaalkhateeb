package com.example.diceroller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.material.button.MaterialButton;

import java.util.concurrent.ThreadLocalRandom;

public class MainActivity extends AppCompatActivity {

    private ImageView ivDiceFace;
    private Button btnRollDice;
    private MaterialButton btnToggleTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ivDiceFace = findViewById(R.id.ivDiceFace);
        btnRollDice = findViewById(R.id.btnRollDice);
        btnToggleTheme = findViewById(R.id.btnToggleTheme);

        renderDiceFace(1);
        updateThemeButtonText();

        btnRollDice.setOnClickListener(v -> {
            int rolledValue = ThreadLocalRandom.current().nextInt(1, 7);
            renderDiceFace(rolledValue);
        });

        btnToggleTheme.setOnClickListener(v -> {
            int currentMode = AppCompatDelegate.getDefaultNightMode();
            if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            }
        });
    }

    private void updateThemeButtonText() {
        int currentMode = AppCompatDelegate.getDefaultNightMode();
        if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
            btnToggleTheme.setText(R.string.toggle_light_mode);
        } else {
            btnToggleTheme.setText(R.string.toggle_dark_mode);
        }
    }

    private void renderDiceFace(int value) {
        int drawableResId;
        switch (value) {
            case 1:
                drawableResId = R.drawable.dio1;
                break;
            case 2:
                drawableResId = R.drawable.dio2;
                break;
            case 3:
                drawableResId = R.drawable.dio3; // مؤقتاً لحد ما تضيفي صورة الوجه الثالث
                break;
            case 4:
                drawableResId = R.drawable.dio4;
                break;
            case 5:
                drawableResId = R.drawable.dio5;
                break;
            default:
                drawableResId = R.drawable.dio66;
                break;
        }
        ivDiceFace.setImageResource(drawableResId);
        ivDiceFace.setContentDescription(getString(R.string.dice_value_desc, value));
    }
}