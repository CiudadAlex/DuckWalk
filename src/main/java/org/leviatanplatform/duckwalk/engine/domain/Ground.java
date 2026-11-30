package org.leviatanplatform.duckwalk.engine.domain;

public class Ground {

    private final int[][] matrix;

    private int positionRow;
    private int positionCol;

    public Ground(int matrixSize) {

        matrix = new int[matrixSize][matrixSize];

        positionRow = matrixSize / 2;
        positionCol = matrixSize / 2;
    }
}
