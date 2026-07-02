package game.ui;

import game.engine.GameEngine;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TetrisFrame extends JPanel implements ActionListener, GameEngine.GameListener {

    public static final int CELL_SIZE = 30;

    private final GameEngine engine;
    private final Timer timer;

    public TetrisFrame() {
        engine = new GameEngine();
        engine.setListener(this);

        setPreferredSize(new Dimension(GameRenderer.getPanelWidth(), GameRenderer.getPanelHeight()));
        setBackground(Color.BLACK);
        setFocusable(true);

        InputHandler inputHandler = new InputHandler(engine, this::restart, this::repaint);
        addKeyListener(inputHandler);

        timer = new Timer(500, this);
        engine.start();
        timer.start();
    }

    private void restart() {
        timer.stop();
        engine.start();
        timer.setDelay(500);
        timer.start();
    }

    @Override
    public void onSpeedChanged(int delayMs) {
        timer.setDelay(delayMs);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        engine.tick();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        GameRenderer.render((Graphics2D) g, engine);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tetris - \u4fc4\u7f57\u65af\u65b9\u5757");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            TetrisFrame game = new TetrisFrame();
            frame.add(game);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}