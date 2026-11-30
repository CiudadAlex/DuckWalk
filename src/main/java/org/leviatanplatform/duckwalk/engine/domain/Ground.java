package org.leviatanplatform.duckwalk.engine.domain;

public class Ground {

    private final int[][] matrix;

    private int currentRow;
    private int currentCol;

    private Direction currentDirection;

    public Ground(int matrixSize) {

        matrix = new int[matrixSize][matrixSize];

        currentRow = matrixSize / 2;
        currentCol = matrixSize / 2;
        currentDirection = Direction.UP;
    }
}
