package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etBillAmount;
    private TextInputEditText etTipPercent;
    private MaterialSwitch swRoundUp;
    private TextView tvTipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etBillAmount = findViewById(R.id.etBillAmount);
        etTipPercent = findViewById(R.id.etTipPercent);
        swRoundUp = findViewById(R.id.swRoundUp);
        tvTipResult = findViewById(R.id.tvTipResult);

        calculateTip();

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) { }
        };

        etBillAmount.addTextChangedListener(watcher);
        etTipPercent.addTextChangedListener(watcher);
        swRoundUp.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());
    }

    private void calculateTip() {
        double bill = parseDoubleSafe(etBillAmount.getText());
        double percent = parseDoubleSafe(etTipPercent.getText());

        double tip = bill * (percent / 100.0);
        if (swRoundUp.isChecked()) {
            tip = Math.ceil(tip);
        }

        String formatted = NumberFormat.getCurrencyInstance(Locale.US).format(tip);
        tvTipResult.setText(getString(R.string.tip_amount, formatted));
    }

    private double parseDoubleSafe(Editable text) {
        if (text == null) return 0.0;
        String raw = text.toString().trim();
        if (raw.isEmpty()) return 0.0;
        try {
            return Double.parseDouble(raw);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}