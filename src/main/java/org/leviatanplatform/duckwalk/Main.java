package org.leviatanplatform.duckwalk;

import org.leviatanplatform.duckwalk.engine.domain.CellValueToTurnMap;
import org.leviatanplatform.duckwalk.engine.domain.Ground;
import org.leviatanplatform.duckwalk.engine.domain.Turn;
import org.leviatanplatform.duckwalk.visualizer.GroundVisualizer;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        int w = 1000;
        int h = 800;
        int pixelScale = 15;
        int matrixSize = 300;
        CellValueToTurnMap cellValueToTurnMap = new CellValueToTurnMap(Turn.LEFT, Turn.RIGHT);

        Ground ground = new Ground(matrixSize, cellValueToTurnMap);

        SwingUtilities.invokeLater(() -> {
            GroundVisualizer groundVisualizer = new GroundVisualizer(ground, w, h, pixelScale);
            groundVisualizer.show();
        });
    }
}
