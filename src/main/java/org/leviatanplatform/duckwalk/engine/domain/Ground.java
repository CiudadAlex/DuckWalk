package org.leviatanplatform.duckwalk.engine.domain;

public class Ground {

    private final int[][] matrix;
    private final int matrixSize;
    private final int maxCellValue;

    private CellValueToTurnMap cellValueToTurnMap;
    private int currentRow;
    private int currentCol;

    private Direction currentDirection;

    private MovementListener movementListener;

    public Ground(int matrixSize, CellValueToTurnMap cellValueToTurnMap) {

        this.matrix = new int[matrixSize][matrixSize];
        this.matrixSize = matrixSize;
        this.maxCellValue = cellValueToTurnMap.getMaxCellValue();

        this.currentRow = matrixSize / 2;
        this.currentCol = matrixSize / 2;
        this.currentDirection = Direction.UP;

        this.cellValueToTurnMap = cellValueToTurnMap;
    }

    public void setMovementListener(MovementListener movementListener) {
        this.movementListener = movementListener;
    }

    public void moveUntilEscapeGround() {

        boolean stillInside = true;
        int countMoves = 0;

        while (stillInside) {
            stillInside = move();
            countMoves++;
        }

        System.out.println("Finished in " + countMoves + " moves");
    }

    public boolean move() {

        int cellValue = this.matrix[currentRow][currentCol];
        Turn turn = this.cellValueToTurnMap.getTurn(cellValue);

        this.currentDirection = this.currentDirection.getTurnedDirection(turn);
        this.currentRow += currentDirection.getAddToRow();
        this.currentCol += currentDirection.getAddToCol();

        boolean insideLimits = currentRow >= 0 && currentCol >= 0 && currentRow < matrixSize && currentCol < matrixSize;

        if (!insideLimits) {
            return false;
        }

        this.matrix[currentRow][currentCol] = getNextCellValue(cellValue);

        if (movementListener != null) {
            movementListener.movementDone();
        }

        return true;
    }

    private int getNextCellValue(int cellValue) {
        return (cellValue + 1) % (maxCellValue + 1);
    }

    public int getMatrixSize() {
        return matrixSize;
    }

    public int getCellValue(int row, int col) {
        return this.matrix[row][col];
    }
}
