package game.ui;

import game.engine.GameEngine;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class InputHandler extends KeyAdapter {

    private final GameEngine engine;
    private final Runnable onRestart;
    private final Runnable onRepaint;

    public InputHandler(GameEngine engine, Runnable onRestart, Runnable onRepaint) {
        this.engine = engine;
        this.onRestart = onRestart;
        this.onRepaint = onRepaint;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (engine.isGameOver()) {
            if (e.getKeyCode() == KeyEvent.VK_R) {
                onRestart.run();
                onRepaint.run();
            }
            return;
        }

        if (e.getKeyCode() == KeyEvent.VK_P) {
            engine.togglePause();
            onRepaint.run();
            return;
        }

        if (engine.isPaused()) return;

        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT  -> engine.moveLeft();
            case KeyEvent.VK_RIGHT -> engine.moveRight();
            case KeyEvent.VK_DOWN  -> engine.softDrop();
            case KeyEvent.VK_UP    -> engine.rotate();
            case KeyEvent.VK_SPACE -> engine.hardDrop();
        }
        onRepaint.run();
    }
}