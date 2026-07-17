package com.elbakian.blockflow.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Описание формы блока
public final class PieceShape {
    private final String NAME;
    private final List<CellPosition> CELLS;
    private final int WIDTH;
    private final int HEIGHT;

    public PieceShape(String name, List<CellPosition> cells) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Shape name must not be empty");
        }
        if (cells == null || cells.isEmpty()) {
            throw new IllegalArgumentException("A shape must contain at least one cell");
        }

        List<CellPosition> copy = new ArrayList<CellPosition>(cells.size());
        Set<CellPosition> uniqueCells = new HashSet<CellPosition>();
        int maxRow = 0;
        int maxColumn = 0;

        for (CellPosition cell : cells) {
            if (cell == null || cell.getRow() < 0 || cell.getColumn() < 0) {
                throw new IllegalArgumentException("Shape coordinates must be non-negative");
            }
            if (!uniqueCells.add(cell)) {
                throw new IllegalArgumentException("Shape contains duplicate cells");
            }
            copy.add(cell);
            maxRow = Math.max(maxRow, cell.getRow());
            maxColumn = Math.max(maxColumn, cell.getColumn());
        }

        this.NAME = name;
        this.CELLS = Collections.unmodifiableList(copy);
        this.WIDTH = maxColumn + 1;
        this.HEIGHT = maxRow + 1;
    }

    public static PieceShape of(String name, int[][] coordinates) {
        if (coordinates == null) {
            throw new IllegalArgumentException("Coordinates must not be null");
        }
        List<CellPosition> cells = new ArrayList<CellPosition>(coordinates.length);
        for (int[] coordinate : coordinates) {
            if (coordinate == null || coordinate.length != 2) {
                throw new IllegalArgumentException("Each coordinate must contain row and column");
            }
            cells.add(new CellPosition(coordinate[0], coordinate[1]));
        }
        return new PieceShape(name, cells);
    }

    public String getName() {
        return NAME;
    }

    public List<CellPosition> getCells() {
        return CELLS;
    }

    public int getCellCount() {
        return CELLS.size();
    }

    public int getWidth() {
        return WIDTH;
    }

    public int getHeight() {
        return HEIGHT;
    }
}
