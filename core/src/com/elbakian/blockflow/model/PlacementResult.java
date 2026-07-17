package com.elbakian.blockflow.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// результат хода и список удалённых линий
public final class PlacementResult {
    private static final PlacementResult INVALID =
        new PlacementResult(false, 0, Collections.<Integer>emptyList(), Collections.<Integer>emptyList());

    private final boolean PLACED;
    private final int PLACED_CELL_COUNT;
    private final List<Integer> CLEARED_ROWS;
    private final List<Integer> CLEARED_COLUMNS;

    private PlacementResult(boolean placed, int placedCellCount,
                            List<Integer> clearedRows, List<Integer> clearedColumns) {
        this.PLACED = placed;
        this.PLACED_CELL_COUNT = placedCellCount;
        this.CLEARED_ROWS = Collections.unmodifiableList(new ArrayList<Integer>(clearedRows));
        this.CLEARED_COLUMNS = Collections.unmodifiableList(new ArrayList<Integer>(clearedColumns));
    }

    public static PlacementResult invalid() {
        return INVALID;
    }

    public static PlacementResult placed(int placedCellCount,
                                         List<Integer> clearedRows,
                                         List<Integer> clearedColumns) {
        return new PlacementResult(true, placedCellCount, clearedRows, clearedColumns);
    }

    public boolean isPlaced() {
        return PLACED;
    }

    public int getPlacedCellCount() {
        return PLACED_CELL_COUNT;
    }

    public List<Integer> getClearedRows() {
        return CLEARED_ROWS;
    }

    public List<Integer> getClearedColumns() {
        return CLEARED_COLUMNS;
    }

    public int getClearedLineCount() {
        return CLEARED_ROWS.size() + CLEARED_COLUMNS.size();
    }
}
