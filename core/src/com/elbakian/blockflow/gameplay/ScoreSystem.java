package com.elbakian.blockflow.gameplay;

import com.elbakian.blockflow.model.PlacementResult;

// Подсчет очков и комбо после каждого хода
public class ScoreSystem {
    private int score;
    private int combo;

    public void addMove(PlacementResult result) {
        score += result.getPlacedCellCount() * 5;

        int lines = result.getClearedLineCount();
        if (lines == 0) {
            combo = 0;
            return;
        }

        combo++;
        score += getLineScore(lines);
        score += combo * 50;
    }

    private int getLineScore(int lines) {
        if (lines == 1) return 100;
        if (lines == 2) return 250;
        if (lines == 3) return 450;
        if (lines == 4) return 700;
        return 700 + (lines - 4) * 200;
    }

    public void reset() {
        score = 0;
        combo = 0;
    }

    public int getScore() {
        return score;
    }

    public int getCombo() {
        return combo;
    }
}
