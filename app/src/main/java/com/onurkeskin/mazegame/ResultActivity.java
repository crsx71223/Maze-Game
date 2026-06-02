package com.onurkeskin.mazegame;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class ResultActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        Button btnRestart = findViewById(R.id.btnRestart);
        Button btnMenu = findViewById(R.id.btnMenu);

        btnRestart.setOnClickListener(v -> {
            MazeManager.getInstance().resetMaze();
            startActivity(new Intent(ResultActivity.this, GameActivity.class));
            finish();
        });

        btnMenu.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}
