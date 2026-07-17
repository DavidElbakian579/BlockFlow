package com.elbakian.blockflow;

import com.elbakian.blockflow.gameplay.PieceGenerator;
import com.elbakian.blockflow.gameplay.ScoreSystem;
import com.elbakian.blockflow.model.Board;
import com.elbakian.blockflow.model.PieceShape;
import com.elbakian.blockflow.model.PlacementResult;

import java.util.HashSet;
import java.util.Set;

// Простые тесты без дополнительных библиотек
public class ModelTests {
    public static void main(String[] args) {
        testPlacementRules();
        testLineClearAndScore();
        testCompleteShapeBag();
        System.out.println("All Block Flow model tests passed");
    }

    // проверяет отдельный класс Board
    private static void testPlacementRules() {
        Board board = new Board();
        PieceShape square = PieceShape.of("square", new int[][]{
            {0, 0}, {0, 1}, {1, 0}, {1, 1}
        });

        check(board.canPlace(square, 0, 0), "Square must fit on an empty board");
        check(!board.canPlace(square, 7, 7), "Square must not cross the board border");
        check(board.place(square, 0, 0).isPlaced(), "First placement must succeed");
        check(!board.place(square, 0, 0).isPlaced(), "Overlapping placement must fail");
    }

    // проверяет взаимодействие Board и ScoreSystem
    private static void testLineClearAndScore() {
        Board board = new Board();
        ScoreSystem score = new ScoreSystem();
        PieceShape single = PieceShape.of("single", new int[][]{{0, 0}});

        for (int column = 0; column < Board.SIZE; column++) {
            PlacementResult result = board.place(single, 0, column);
            score.addMove(result);
        }

        check(board.getOccupiedCellCount() == 0, "Completed row must disappear");
        check(score.getScore() == 190, "Completed row must give 190 total points");
        check(score.getCombo() == 1, "Completed row must start a combo");
    }

    // проверяет генератор и наличие всех 29 фигур
    private static void testCompleteShapeBag() {
        Board board = new Board();
        PieceGenerator generator = new PieceGenerator();
        Set<String> names = new HashSet<String>();

        for (int setNumber = 0; setNumber < 10; setNumber++) {
            PieceShape[] pieces = generator.createSet(board);
            for (PieceShape piece : pieces) names.add(piece.getName());
        }

        check(names.size() == 29, "One bag cycle must contain all 29 shapes");
        check(names.contains("short L 1"), "Short L shape must be generated");
        check(names.contains("large L 1"), "Large L shape must be generated");
        check(names.contains("rectangle 2 by 3"), "Rectangle must be generated");
        check(names.contains("zigzag horizontal"), "Staircase must be generated");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
