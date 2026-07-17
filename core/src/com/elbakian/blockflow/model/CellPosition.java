package com.elbakian.blockflow.model;

import java.util.Objects;

// Координаты клетки
public final class CellPosition {
    private final int ROW;
    private final int COLUMN;

    public CellPosition(int row, int column) {
        this.ROW = row;
        this.COLUMN = column;
    }

    public int getRow() {
        return ROW;
    }

    public int getColumn() {
        return COLUMN;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof CellPosition)) return false;
        CellPosition other = (CellPosition) object;
        return ROW == other.ROW && COLUMN == other.COLUMN;
    }

    @Override
    public int hashCode() {
        return Objects.hash(ROW, COLUMN);
    }

    @Override
    public String toString() {
        return "CellPosition{" + "row=" + ROW + ", column=" + COLUMN + '}';
    }
}
