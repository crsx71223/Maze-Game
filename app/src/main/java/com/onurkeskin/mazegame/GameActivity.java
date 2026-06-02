package com.onurkeskin.mazegame;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class GameActivity extends AppCompatActivity {

    private Button btnUp, btnDown, btnLeft, btnRight;
    private TextView tvRoomInfo;
    private MazeManager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        btnUp = findViewById(R.id.btnUp);
        btnDown = findViewById(R.id.btnDown);
        btnLeft = findViewById(R.id.btnLeft);
        btnRight = findViewById(R.id.btnRight);
        tvRoomInfo = findViewById(R.id.tvRoomInfo);

        manager = MazeManager.getInstance();
        updateUI();
    }

    private void updateUI() {
        int r = manager.currentRow;
        int c = manager.currentCol;
        int roomValue = manager.maze[r][c];

        if (roomValue == 0) {
            startActivity(new Intent(this, ResultActivity.class));
            finish();
            return;
        }

        tvRoomInfo.setText("Row: " + r + "\nCol: " + c + "\nRoom Value: " + roomValue);

        boolean canLeft  = (roomValue & 1) != 0 && c > 0;
        boolean canRight = (roomValue & 2) != 0 && c < manager.maze[0].length - 1;
        boolean canUp    = (roomValue & 4) != 0 && r > 0;
        boolean canDown  = (roomValue & 8) != 0 && r < manager.maze.length - 1;

        setupButton(btnLeft, canLeft, 0, -1);
        setupButton(btnRight, canRight, 0, 1);
        setupButton(btnUp, canUp, -1, 0);
        setupButton(btnDown, canDown, 1, 0);
    }

    private void setupButton(Button btn, boolean canMove, int dRow, int dCol) {
        btn.setEnabled(canMove);
        btn.setBackgroundTintList(ColorStateList.valueOf(canMove ? Color.GREEN : Color.LTGRAY));

        btn.setOnClickListener(v -> {
            manager.currentRow += dRow;
            manager.currentCol += dCol;
            updateUI();
        });
    }
}