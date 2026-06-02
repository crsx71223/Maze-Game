package com.onurkeskin.mazegame;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

// Name: Onur Keskin
// Student ID: 54825
// Lab Number: 5

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStart = findViewById(R.id.btnStart);
        btnStart.setOnClickListener(v -> {
            MazeManager.getInstance().resetMaze();
            startActivity(new Intent(MainActivity.this, GameActivity.class));
        });
    }
}
