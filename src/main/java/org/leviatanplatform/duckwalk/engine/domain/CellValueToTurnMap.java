package org.leviatanplatform.duckwalk.engine.domain;

import java.util.List;

public class CellValueToTurnMap {

    private final List<Turn> listTurn;

    public CellValueToTurnMap(Turn... arrayTurn) {
        this.listTurn = List.of(arrayTurn);
    }

    public Turn getTurn(int cellValue) {
        return listTurn.get(cellValue);
    }

    public int getMaxCellValue() {
        return listTurn.size() - 1;
    }
}
