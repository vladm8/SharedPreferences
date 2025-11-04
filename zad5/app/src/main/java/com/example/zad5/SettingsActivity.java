package com.example.zad5;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

public class SettingsActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "AppSettings";
    private static final String NAME_KEY = "UserName";
    private static final String NOTIFICATIONS_KEY = "NotificationsEnabled";

    private EditText nameInput;
    private Switch notificationsSwitch;
    private Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        nameInput = findViewById(R.id.nameInput);
        notificationsSwitch = findViewById(R.id.notificationsSwitch);
        saveButton = findViewById(R.id.saveButton);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String savedName = prefs.getString(NAME_KEY, "");
        boolean notificationsEnabled = prefs.getBoolean(NOTIFICATIONS_KEY, true);

        nameInput.setText(savedName);
        notificationsSwitch.setChecked(notificationsEnabled);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();
                editor.putString(NAME_KEY, nameInput.getText().toString());
                editor.putBoolean(NOTIFICATIONS_KEY, notificationsSwitch.isChecked());
                editor.apply();

                Toast.makeText(SettingsActivity.this, "Ustawienia zapisane!", Toast.LENGTH_SHORT).show();
                finish(); 
            }
        });
    }
}