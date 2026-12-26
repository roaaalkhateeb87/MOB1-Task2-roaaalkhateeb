package com.example.lemonade;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

import java.util.concurrent.ThreadLocalRandom;

public class MainActivity extends AppCompatActivity {

    private int stage = 1; // 1: tree, 2: squeeze, 3: drink, 4: restart
    private int squeezeCount = -1;

    private TextView tvInstruction;
    private TextView tvCounter;
    private ImageView ivLemonStage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvInstruction = findViewById(R.id.tvInstruction);
        tvCounter = findViewById(R.id.tvCounter);
        ivLemonStage = findViewById(R.id.ivLemonStage);
        MaterialCardView cardLemon = findViewById(R.id.cardLemon);

        updateUi();

        cardLemon.setOnClickListener(v -> {
            if (stage == 1) {
                stage = 2;
                squeezeCount = ThreadLocalRandom.current().nextInt(2, 6);
            } else if (stage == 2) {
                squeezeCount--;
                if (squeezeCount <= 0) {
                    stage = 3;
                }
            } else if (stage == 3) {
                stage = 4;
                squeezeCount = -1;
            } else {
                stage = 1;
            }
            updateUi();
        });
    }

    private void updateUi() {
        if (stage == 1) {
            tvInstruction.setText(R.string.lemon_select);
            ivLemonStage.setImageResource(R.drawable.tree);
            tvCounter.setText("");
        } else if (stage == 2) {
            tvInstruction.setText(R.string.lemon_squeeze);
            ivLemonStage.setImageResource(R.drawable.lemon);
            tvCounter.setText(getString(R.string.remaining_squeezes, squeezeCount));
        } else if (stage == 3) {
            tvInstruction.setText(R.string.lemon_drink);
            ivLemonStage.setImageResource(R.drawable.lemonada);
            tvCounter.setText("");
        } else {
            tvInstruction.setText(R.string.lemon_empty_glass);
            ivLemonStage.setImageResource(R.drawable.kob);
            tvCounter.setText("");
        }
    }
}