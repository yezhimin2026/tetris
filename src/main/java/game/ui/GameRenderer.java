package game.ui;

import game.engine.GameEngine;
import game.model.Board;
import java.awt.*;

public class GameRenderer {

    private static final int SIDEBAR_WIDTH = 160;
    private static final int NEXT_PIECE_CELL = 22;

    public static int getPanelWidth() {
        return Board.WIDTH * TetrisFrame.CELL_SIZE + SIDEBAR_WIDTH;
    }

    public static int getPanelHeight() {
        return Board.HEIGHT * TetrisFrame.CELL_SIZE;
    }

    public static void render(Graphics2D g2, GameEngine engine) {
        int cellSize = TetrisFrame.CELL_SIZE;
        Board board = engine.getBoard();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawBoardBackground(g2, cellSize);
        drawLockedCells(g2, board, cellSize);
        drawGhostPiece(g2, engine, cellSize);
        drawCurrentPiece(g2, engine, cellSize);
        drawBoardBorder(g2, cellSize);
        drawSidebar(g2, engine, cellSize);
        drawOverlay(g2, engine, cellSize);
    }

    private static void drawBoardBackground(Graphics2D g2, int cellSize) {
        g2.setColor(new Color(20, 20, 20));
        g2.fillRect(0, 0, Board.WIDTH * cellSize, Board.HEIGHT * cellSize);

        g2.setColor(new Color(40, 40, 40));
        for (int i = 0; i <= Board.WIDTH; i++)
            g2.drawLine(i * cellSize, 0, i * cellSize, Board.HEIGHT * cellSize);
        for (int i = 0; i <= Board.HEIGHT; i++)
            g2.drawLine(0, i * cellSize, Board.WIDTH * cellSize, i * cellSize);
    }

    private static void drawLockedCells(Graphics2D g2, Board board, int cellSize) {
        for (int row = 0; row < Board.HEIGHT; row++) {
            for (int col = 0; col < Board.WIDTH; col++) {
                Color c = board.getCell(row, col);
                if (c != null) drawCell(g2, col, row, c, cellSize);
            }
        }
    }

    private static void drawGhostPiece(Graphics2D g2, GameEngine engine, int cellSize) {
        if (engine.isGameOver() || engine.isPaused()) return;
        int ghostY = engine.getGhostY();
        if (ghostY == engine.getCurrentY()) return;

        Color base = engine.getCurrentTetromino().getColor();
        Color ghost = new Color(base.getRed(), base.getGreen(), base.getBlue(), 50);
        for (int[] cell : engine.getCurrentShape()) {
            int x = engine.getCurrentX() + cell[0];
            int y = ghostY + cell[1];
            if (y >= 0) drawCellGhost(g2, x, y, ghost, cellSize);
        }
    }

    private static void drawCurrentPiece(Graphics2D g2, GameEngine engine, int cellSize) {
        if (engine.isGameOver()) return;
        Color color = engine.getCurrentTetromino().getColor();
        for (int[] cell : engine.getCurrentShape()) {
            int x = engine.getCurrentX() + cell[0];
            int y = engine.getCurrentY() + cell[1];
            if (y >= 0) drawCell(g2, x, y, color, cellSize);
        }
    }

    private static void drawBoardBorder(Graphics2D g2, int cellSize) {
        g2.setColor(Color.WHITE);
        g2.drawRect(0, 0, Board.WIDTH * cellSize, Board.HEIGHT * cellSize);
    }

    private static void drawSidebar(Graphics2D g2, GameEngine engine, int cellSize) {
        int sx = Board.WIDTH * cellSize + 15;

        g2.setColor(Color.WHITE);

        g2.setFont(new Font("Consolas", Font.BOLD, 16));
        g2.drawString("NEXT", sx, 30);
        drawNextPiece(g2, engine.getNextTetromino(), sx, 45);

        g2.setFont(new Font("Consolas", Font.BOLD, 16));
        g2.drawString("SCORE", sx, 140);
        g2.setFont(new Font("Consolas", Font.PLAIN, 14));
        g2.drawString(String.valueOf(engine.getScore()), sx, 162);

        g2.setFont(new Font("Consolas", Font.BOLD, 16));
        g2.drawString("LINES", sx, 200);
        g2.setFont(new Font("Consolas", Font.PLAIN, 14));
        g2.drawString(String.valueOf(engine.getLinesCleared()), sx, 222);

        g2.setFont(new Font("Consolas", Font.BOLD, 16));
        g2.drawString("LEVEL", sx, 260);
        g2.setFont(new Font("Consolas", Font.PLAIN, 14));
        g2.drawString(String.valueOf(engine.getLevel()), sx, 282);

        g2.setFont(new Font("Consolas", Font.PLAIN, 11));
        g2.setColor(new Color(150, 150, 150));
        g2.drawString("\u2190 \u2192  Move", sx, 340);
        g2.drawString("\u2191    Rotate", sx, 358);
        g2.drawString("\u2193    Soft Drop", sx, 376);
        g2.drawString("Space Hard Drop", sx, 394);
        g2.drawString("P     Pause", sx, 412);
        g2.drawString("R     Restart", sx, 430);
    }

    private static void drawNextPiece(Graphics2D g2, game.model.Tetromino tetromino, int sx, int sy) {
        if (tetromino == null) return;
        for (int[] cell : tetromino.getShape()) {
            int px = sx + cell[0] * NEXT_PIECE_CELL;
            int py = sy + cell[1] * NEXT_PIECE_CELL;
            g2.setColor(tetromino.getColor());
            g2.fillRect(px + 1, py + 1, NEXT_PIECE_CELL - 2, NEXT_PIECE_CELL - 2);
            g2.setColor(tetromino.getColor().brighter());
            g2.drawLine(px + 1, py + 1, px + NEXT_PIECE_CELL - 2, py + 1);
            g2.drawLine(px + 1, py + 1, px + 1, py + NEXT_PIECE_CELL - 2);
            g2.setColor(tetromino.getColor().darker());
            g2.drawLine(px + NEXT_PIECE_CELL - 2, py + 1, px + NEXT_PIECE_CELL - 2, py + NEXT_PIECE_CELL - 2);
            g2.drawLine(px + 1, py + NEXT_PIECE_CELL - 2, px + NEXT_PIECE_CELL - 2, py + NEXT_PIECE_CELL - 2);
        }
    }

    private static void drawOverlay(Graphics2D g2, GameEngine engine, int cellSize) {
        if (!engine.isGameOver() && !engine.isPaused()) return;

        g2.setColor(new Color(0, 0, 0, 150));
        g2.fillRect(0, 0, Board.WIDTH * cellSize, Board.HEIGHT * cellSize);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Consolas", Font.BOLD, 28));
        String msg = engine.isGameOver() ? "GAME OVER" : "PAUSED";
        FontMetrics fm = g2.getFontMetrics();
        int tw = fm.stringWidth(msg);
        int centerX = (Board.WIDTH * cellSize - tw) / 2;
        int centerY = Board.HEIGHT * cellSize / 2;
        g2.drawString(msg, centerX, centerY);

        if (engine.isGameOver()) {
            g2.setFont(new Font("Consolas", Font.PLAIN, 14));
            String hint = "Press R to restart";
            tw = g2.getFontMetrics().stringWidth(hint);
            g2.drawString(hint, (Board.WIDTH * cellSize - tw) / 2, centerY + 30);
        }
    }

    private static void drawCell(Graphics2D g2, int x, int y, Color color, int cellSize) {
        int px = x * cellSize;
        int py = y * cellSize;
        g2.setColor(color);
        g2.fillRect(px + 1, py + 1, cellSize - 2, cellSize - 2);
        g2.setColor(color.brighter());
        g2.drawLine(px + 1, py + 1, px + cellSize - 2, py + 1);
        g2.drawLine(px + 1, py + 1, px + 1, py + cellSize - 2);
        g2.setColor(color.darker());
        g2.drawLine(px + cellSize - 2, py + 1, px + cellSize - 2, py + cellSize - 2);
        g2.drawLine(px + 1, py + cellSize - 2, px + cellSize - 2, py + cellSize - 2);
    }

    private static void drawCellGhost(Graphics2D g2, int x, int y, Color color, int cellSize) {
        int px = x * cellSize;
        int py = y * cellSize;
        g2.setColor(color);
        g2.fillRect(px + 1, py + 1, cellSize - 2, cellSize - 2);
    }
}