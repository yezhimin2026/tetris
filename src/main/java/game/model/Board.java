package game.model;

import java.awt.Color;

public class Board {

    public static final int WIDTH = 10;
    public static final int HEIGHT = 20;

    private final Color[][] grid = new Color[HEIGHT][WIDTH];

    public boolean isValidPosition(int[][] shape, int posX, int posY) {
        for (int[] cell : shape) {
            int x = posX + cell[0];
            int y = posY + cell[1];
            if (x < 0 || x >= WIDTH || y >= HEIGHT) return false;
            if (y >= 0 && grid[y][x] != null) return false;
        }
        return true;
    }

    public void lockPiece(int[][] shape, int posX, int posY, Color color) {
        for (int[] cell : shape) {
            int x = posX + cell[0];
            int y = posY + cell[1];
            if (y >= 0 && y < HEIGHT && x >= 0 && x < WIDTH) {
                grid[y][x] = color;
            }
        }
    }

    public int clearLines() {
        int cleared = 0;
        for (int row = HEIGHT - 1; row >= 0; row--) {
            boolean full = true;
            for (int col = 0; col < WIDTH; col++) {
                if (grid[row][col] == null) { full = false; break; }
            }
            if (full) {
                cleared++;
                for (int r = row; r > 0; r--) {
                    System.arraycopy(grid[r - 1], 0, grid[r], 0, WIDTH);
                }
                grid[0] = new Color[WIDTH];
                row++;
            }
        }
        return cleared;
    }

    public void reset() {
        for (int row = 0; row < HEIGHT; row++) {
            for (int col = 0; col < WIDTH; col++) {
                grid[row][col] = null;
            }
        }
    }

    public Color getCell(int row, int col) {
        return grid[row][col];
    }
}