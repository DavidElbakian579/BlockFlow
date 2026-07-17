package com.elbakian.blockflow.model;

import java.util.ArrayList;
import java.util.List;

// поле 8×8, правила размещения и удаления линий
public final class Board {
    public static final int SIZE = 8;

    private final boolean[][] OCCUPIED = new boolean[SIZE][SIZE];

    public boolean isOccupied(int row, int column) {
        requireInsideBoard(row, column);
        return OCCUPIED[row][column];
    }


    // проверяет границы и пересечения
    public boolean canPlace(PieceShape shape, int originRow, int originColumn) {
        if (shape == null) return false;

        for (CellPosition cell : shape.getCells()) {
            int row = originRow + cell.getRow();
            int column = originColumn + cell.getColumn();
            if (!isInsideBoard(row, column) || OCCUPIED[row][column]) return false;
        }
        return true;
    }

    // занимает клетки
    public PlacementResult place(PieceShape shape, int originRow, int originColumn) {
        if (!canPlace(shape, originRow, originColumn)) {
            return PlacementResult.invalid();
        }

        for (CellPosition cell : shape.getCells()) {
            OCCUPIED[originRow + cell.getRow()][originColumn + cell.getColumn()] = true;
        }

        List<Integer> fullRows = findFullRows();
        List<Integer> fullColumns = findFullColumns();
        clearLines(fullRows, fullColumns);
        return PlacementResult.placed(shape.getCellCount(), fullRows, fullColumns);
    }

    // перебирает возможные позиции фигуры. Он нужен для определения конца игры
    public boolean hasSpaceFor(PieceShape shape) {
        if (shape == null || shape.getWidth() > SIZE || shape.getHeight() > SIZE) return false;

        int lastRow = SIZE - shape.getHeight();
        int lastColumn = SIZE - shape.getWidth();
        for (int row = 0; row <= lastRow; row++) {
            for (int column = 0; column <= lastColumn; column++) {
                if (canPlace(shape, row, column)) return true;
            }
        }
        return false;
    }

    public int getOccupiedCellCount() {
        int count = 0;
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                if (OCCUPIED[row][column]) count++;
            }
        }
        return count;
    }

    public void clear() {
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                OCCUPIED[row][column] = false;
            }
        }
    }

    // ищет полные строки
    private List<Integer> findFullRows() {
        List<Integer> fullRows = new ArrayList<Integer>();
        for (int row = 0; row < SIZE; row++) {
            boolean full = true;
            for (int column = 0; column < SIZE; column++) {
                if (!OCCUPIED[row][column]) {
                    full = false;
                    break;
                }
            }
            if (full) fullRows.add(row);
        }
        return fullRows;
    }

    // ищет полные столбцы
    private List<Integer> findFullColumns() {
        List<Integer> fullColumns = new ArrayList<Integer>();
        for (int column = 0; column < SIZE; column++) {
            boolean full = true;
            for (int row = 0; row < SIZE; row++) {
                if (!OCCUPIED[row][column]) {
                    full = false;
                    break;
                }
            }
            if (full) fullColumns.add(column);
        }
        return fullColumns;
    }

    // очищает найденные линии
    private void clearLines(List<Integer> rows, List<Integer> columns) {
        for (int row : rows) {
            for (int column = 0; column < SIZE; column++) OCCUPIED[row][column] = false;
        }
        for (int column : columns) {
            for (int row = 0; row < SIZE; row++) OCCUPIED[row][column] = false;
        }
    }

    private boolean isInsideBoard(int row, int column) {
        return row >= 0 && row < SIZE && column >= 0 && column < SIZE;
    }

    private void requireInsideBoard(int row, int column) {
        if (!isInsideBoard(row, column)) {
            throw new IndexOutOfBoundsException(
                "Cell is outside the board: row=" + row + ", column=" + column
            );
        }
    }
}
