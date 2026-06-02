package com.example.mazegame;

public class MazeManager {
    private static MazeManager instance;
    public int[][] maze;
    public int currentRow;
    public int currentCol;
    public int startRow;
    public int startCol;

    private MazeManager() {
        resetMaze();
    }

    public static MazeManager getInstance() {
        if (instance == null) {
            instance = new MazeManager();
        }
        return instance;
    }

    public void resetMaze() {
        maze = new int[][] {
                {10,  8, 10,  9},
                {28,  1,  0, 12},
                {12, 10,  9, 13},
                { 6,  5,  6,  5}
        };

        // Start room detection placeholder
        startRow = 0;
        startCol = 0;
        currentRow = startRow;
        currentCol = startCol;
    }
}