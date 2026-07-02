package game.engine;

import game.model.Board;
import game.model.Tetromino;
import java.util.Random;

public class GameEngine {

    private static final int[] LINE_POINTS = {0, 100, 300, 500, 800};
    private static final int LINES_PER_LEVEL = 10;
    private static final int BASE_DELAY = 500;
    private static final int MIN_DELAY = 100;
    private static final int DELAY_STEP = 50;

    private final Board board;
    private final Random random = new Random();

    private int[][] currentShape;
    private Tetromino currentTetromino;
    private int currentX, currentY;

    private Tetromino nextTetromino;

    private int score = 0;
    private int linesCleared = 0;
    private int level = 1;
    private boolean gameOver = false;
    private boolean paused = false;

    private GameListener listener;

    public interface GameListener {
        void onSpeedChanged(int delayMs);
    }

    public GameEngine() {
        this.board = new Board();
    }

    public void setListener(GameListener listener) {
        this.listener = listener;
    }

    public void start() {
        board.reset();
        score = 0;
        linesCleared = 0;
        level = 1;
        gameOver = false;
        paused = false;
        nextTetromino = randomTetromino();
        spawnPiece();
        if (listener != null) listener.onSpeedChanged(BASE_DELAY);
    }

    public void togglePause() {
        if (!gameOver) paused = !paused;
    }

    public void moveLeft() {
        if (!gameOver && !paused) tryMove(currentShape, currentX - 1, currentY);
    }

    public void moveRight() {
        if (!gameOver && !paused) tryMove(currentShape, currentX + 1, currentY);
    }

    public void softDrop() {
        if (!gameOver && !paused) {
            if (board.isValidPosition(currentShape, currentX, currentY + 1)) {
                currentY++;
                score += 1;
            } else {
                lockPiece();
            }
        }
    }

    public void hardDrop() {
        if (gameOver || paused) return;
        while (board.isValidPosition(currentShape, currentX, currentY + 1)) {
            currentY++;
            score += 2;
        }
        lockPiece();
    }

    public void rotate() {
        if (gameOver || paused) return;
        int[][] rotated = rotateShape(currentShape);
        if (board.isValidPosition(rotated, currentX, currentY)) {
            currentShape = rotated;
        } else if (board.isValidPosition(rotated, currentX - 1, currentY)) {
            currentShape = rotated;
            currentX -= 1;
        } else if (board.isValidPosition(rotated, currentX + 1, currentY)) {
            currentShape = rotated;
            currentX += 1;
        }
    }

    private int[][] rotateShape(int[][] shape) {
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

    public int getGhostY() {
        int ghostY = currentY;
        while (board.isValidPosition(currentShape, currentX, ghostY + 1)) ghostY++;
        return ghostY;
    }

    public void tick() {
        if (!gameOver && !paused) softDrop();
    }

    private void tryMove(int[][] shape, int newX, int newY) {
        if (board.isValidPosition(shape, newX, newY)) {
            currentShape = shape;
            currentX = newX;
            currentY = newY;
        }
    }

    private void lockPiece() {
        board.lockPiece(currentShape, currentX, currentY, currentTetromino.getColor());
        int cleared = board.clearLines();
        if (cleared > 0) {
            score += LINE_POINTS[cleared] * level;
            linesCleared += cleared;
            level = linesCleared / LINES_PER_LEVEL + 1;
            int newDelay = Math.max(MIN_DELAY, BASE_DELAY - (level - 1) * DELAY_STEP);
            if (listener != null) listener.onSpeedChanged(newDelay);
        }
        spawnPiece();
    }

    private void spawnPiece() {
        currentTetromino = nextTetromino;
        currentShape = currentTetromino.getShape();
        currentX = Board.WIDTH / 2 - 2;
        currentY = 0;
        nextTetromino = randomTetromino();

        if (!board.isValidPosition(currentShape, currentX, currentY)) {
            gameOver = true;
        }
    }

    private Tetromino randomTetromino() {
        return new Tetromino(random.nextInt(Tetromino.getTypeCount()));
    }

    public Board getBoard() { return board; }
    public int[][] getCurrentShape() { return currentShape; }
    public Tetromino getCurrentTetromino() { return currentTetromino; }
    public Tetromino getNextTetromino() { return nextTetromino; }
    public int getCurrentX() { return currentX; }
    public int getCurrentY() { return currentY; }
    public int getScore() { return score; }
    public int getLinesCleared() { return linesCleared; }
    public int getLevel() { return level; }
    public boolean isGameOver() { return gameOver; }
    public boolean isPaused() { return paused; }
}