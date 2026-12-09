package com.example.projettp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    Button btnCommencer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        btnCommencer = findViewById(R.id.btnCommencer);

        btnCommencer.setOnClickListener(v -> {
            Intent intent = new Intent(
                    WelcomeActivity.this,
                    MenuActivity.class
            );
            startActivity(intent);
        });
    }
}