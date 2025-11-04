package com.example.zad3;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "CounterPrefs";
    private static final String COUNTER_KEY = "LaunchCounter";

    private TextView counterTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        counterTextView = findViewById(R.id.counterTextView);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        int launchCount = prefs.getInt(COUNTER_KEY, 0);

        launchCount++;

        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt(COUNTER_KEY, launchCount);
        editor.apply();

        counterTextView.setText("Liczba uruchomień: " + launchCount);
    }
}