package game.model;

import java.awt.Color;

public class Tetromino {

    private final int[][] shape;
    private final Color color;

    private static final int[][][] SHAPES = {
        {{0,0},{1,0},{2,0},{3,0}},
        {{0,0},{1,0},{0,1},{1,1}},
        {{0,0},{1,0},{2,0},{1,1}},
        {{1,0},{2,0},{0,1},{1,1}},
        {{0,0},{1,0},{1,1},{2,1}},
        {{0,0},{0,1},{1,1},{2,1}},
        {{2,0},{0,1},{1,1},{2,1}}
    };

    private static final Color[] COLORS = {
        new Color(0, 240, 240),
        new Color(240, 240, 0),
        new Color(160, 0, 240),
        new Color(0, 240, 0),
        new Color(240, 0, 0),
        new Color(0, 0, 240),
        new Color(240, 160, 0)
    };

    public Tetromino(int index) {
        this.shape = SHAPES[index];
        this.color = COLORS[index];
    }

    public static int getTypeCount() {
        return SHAPES.length;
    }

    public int[][] getShape() {
        return shape;
    }

    public Color getColor() {
        return color;
    }

    public int[][] rotate() {
        int[][] rotated = new int[shape.length][2];
        for (int i = 0; i < shape.length; i++) {
            rotated[i][0] = -shape[i][1];
            rotated[i][1] = shape[i][0];
        }
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        for (int[] c : rotated) {
            if (c[0] < minX) minX = c[0];
            if (c[1] < minY) minY = c[1];
        }
        for (int[] c : rotated) {
            c[0] -= minX;
            c[1] -= minY;
        }
        return rotated;
    }
}