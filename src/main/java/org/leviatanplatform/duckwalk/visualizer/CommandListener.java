package org.leviatanplatform.duckwalk.visualizer;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class CommandListener extends KeyAdapter {

    private GroundVisualizer groundVisualizer;

    public CommandListener(GroundVisualizer groundVisualizer) {
        this.groundVisualizer = groundVisualizer;
    }

    public void keyPressed(KeyEvent e) {

        int keyCode = e.getKeyCode();
        switch (keyCode) {
            case KeyEvent.VK_2 -> zoomIn();
            case KeyEvent.VK_1 -> zoomOut();
            case KeyEvent.VK_S -> start();
            case KeyEvent.VK_0 -> accelerateExploring();
            case KeyEvent.VK_9 -> decelerateExploring();
            case KeyEvent.VK_H -> help();
        }
    }

    private void zoomIn() {
        groundVisualizer.zoom(1);
    }

    private void zoomOut() {
        groundVisualizer.zoom(-1);
    }

    private void start() {
        groundVisualizer.startExploration();
    }

    private void accelerateExploring() {
        groundVisualizer.accelerateMovement(2);
    }

    private void decelerateExploring() {
        groundVisualizer.accelerateMovement(0.5f);
    }

    private void help() {

        System.out.println("====================================================");
        System.out.println();
        System.out.println("Useful keys:");
        System.out.println(" - 2: Zoom In");
        System.out.println(" - 1: Zoom Out");
        System.out.println(" - S: Start exploring");
        System.out.println(" - 0: Accelerate exploring");
        System.out.println(" - 9: Decelerate exploring");
        System.out.println(" - H: help");
        System.out.println();
        System.out.println("====================================================");
    }

}
