package com.example.affirmations;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rvAffirmations = findViewById(R.id.rvAffirmations);
        rvAffirmations.setLayoutManager(new LinearLayoutManager(this));

        List<AffirmationItem> data = Arrays.asList(
                new AffirmationItem(R.drawable.sea1, R.string.affirmation_1),
                new AffirmationItem(R.drawable.sea2, R.string.affirmation_2),
                new AffirmationItem(R.drawable.sea3, R.string.affirmation_3)
        );

        rvAffirmations.setAdapter(new AffirmationAdapter(data));
    }
}