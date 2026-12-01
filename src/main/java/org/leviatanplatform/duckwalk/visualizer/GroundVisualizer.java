package org.leviatanplatform.duckwalk.visualizer;

import org.leviatanplatform.duckwalk.engine.domain.Ground;
import org.leviatanplatform.duckwalk.engine.domain.MovementListener;

import javax.swing.*;
import java.awt.*;

public class GroundVisualizer implements MovementListener {

    private final PixelCanvas pixelCanvas;
    private Ground ground;
    private final int w;
    private final int h;
    private int millisWaitBetweenMovements = 50;
    private JFrame frame;

    public GroundVisualizer(Ground ground, int w, int h, int pixelScale) {

        this.ground = ground;
        this.w = w;
        this.h = h;

        this.ground.setMovementListener(this);
        this.pixelCanvas = new PixelCanvas(w, h, pixelScale);
    }

    public void show() {

        if (frame == null) {

            frame = new JFrame("Duck Walk Simulator");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(w + 30, h + 50);
            frame.setVisible(true);
            frame.setResizable(false);
            frame.addKeyListener(new CommandListener(this));

            frame.add(pixelCanvas);
        }

        paintCanvas();
    }

    public void zoom(int pixelsToAdd) {
        pixelCanvas.addToPixelScale(pixelsToAdd);
        resetCanvas();
        refreshAll();
    }

    private void refreshAll() {
        paintCanvas();
    }

    public void resetCanvas() {
        SwingUtilities.invokeLater(() -> {
            pixelCanvas.reset();
        });
    }

    public void paintCanvas() {
        SwingUtilities.invokeLater(() -> {
            innerPaintCanvas();
            pixelCanvas.invalidate();
            pixelCanvas.validate();
            pixelCanvas.repaint();
        });
    }

    public void innerPaintCanvas() {

        frame.setTitle("Duck Walk Simulator");

        int rows = ground.getMatrixSize();
        int columns = ground.getMatrixSize();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                Color color = getColor(r, c);
                pixelCanvas.setRectangle(c, r, color);
            }
        }

        pixelCanvas.repaint();
    }

    private Color getColor(int r, int c) {

        int cellValue = ground.getCellValue(r, c);

        if (cellValue == 0) {
            return Color.DARK_GRAY;
        }

        int cellValueMinusOne = cellValue - 1;
        int cellValueMinusOneMod7 = cellValueMinusOne % 7;

        return switch (cellValueMinusOneMod7)  {
            case 0 -> Color.WHITE;
            case 1 -> Color.RED;
            case 2 -> Color.GREEN;
            case 3 -> Color.YELLOW;
            case 4 -> Color.CYAN;
            case 5 -> Color.PINK;
            case 6 -> Color.ORANGE;
            default -> throw new IllegalStateException("Unexpected value: " + cellValue);
        };
    }

    public void startExploration() {

        Thread thread = new Thread(() -> ground.moveUntilEscapeGround());
        thread.start();
    }

    public void accelerateMovement(float acceleratingFactor) {
        millisWaitBetweenMovements = (int) Math.ceil(millisWaitBetweenMovements/acceleratingFactor);
    }

    @Override
    public void movementDone() {

        try {
            Thread.sleep(millisWaitBetweenMovements);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        refreshAll();
    }
}
