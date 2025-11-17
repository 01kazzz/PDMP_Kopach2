package com.example.twoactivities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_second);

        // отримати Intent, який активує дане Activity

        Intent intent = getIntent();

        // отримати стрічку з intent по ключу EXTRA_MESSAGE

        String message = intent.getStringExtra(MainActivity.EXTRA_MESSAGE);

        // використати findViewById() щоб отримати посилання на textView з розмітки

        TextView textView = findViewById(R.id.text_message);

        // встановити текст для textView

        textView.setText(message);
    }
}