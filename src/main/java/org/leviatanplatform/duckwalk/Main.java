package org.leviatanplatform.duckwalk;

import org.leviatanplatform.duckwalk.engine.domain.CellValueToTurnMap;
import org.leviatanplatform.duckwalk.engine.domain.Ground;
import org.leviatanplatform.duckwalk.engine.domain.Turn;
import org.leviatanplatform.duckwalk.visualizer.GroundVisualizer;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        CellValueToTurnMap cellValueToTurnMap2 = new CellValueToTurnMap(Turn.LEFT, Turn.RIGHT);
        CellValueToTurnMap cellValueToTurnMap3 = new CellValueToTurnMap(Turn.LEFT, Turn.RIGHT, Turn.LEFT);
        CellValueToTurnMap cellValueToTurnMap4 = new CellValueToTurnMap(Turn.LEFT, Turn.RIGHT, Turn.LEFT, Turn.LEFT);

        execute(cellValueToTurnMap2);
    }

    private static void execute(CellValueToTurnMap cellValueToTurnMap) {

        int w = 1200;
        int h = 950;
        int pixelScale = 3;
        int matrixSize = 300;

        Ground ground = new Ground(matrixSize, cellValueToTurnMap);

        SwingUtilities.invokeLater(() -> {
            GroundVisualizer groundVisualizer = new GroundVisualizer(ground, w, h, pixelScale);
            groundVisualizer.show();
            groundVisualizer.startExploration();
        });
    }
}
