package com.elbakian.blockflow.gameplay;

import com.elbakian.blockflow.model.Board;
import com.elbakian.blockflow.model.PieceShape;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

// генерируем фигуры, которые являются объектами класса PieceShape
public class PieceGenerator {
    private List<PieceShape> shapes;
    private List<PieceShape> bag;
    private Random random;
    private int bagIndex;

    public PieceGenerator() {
        shapes = new ArrayList<PieceShape>();
        random = new Random();
        createShapes();
        fillBag();
    }

    // Метод создания набора
    public PieceShape[] createSet(Board board) {
        PieceShape[] result = new PieceShape[3];
        for (int index = 0; index < result.length; index++) {
            result[index] = getNextShape();
        }

        if (!hasSuitablePiece(result, board)) {
            replaceWithSuitablePiece(result, board);
        }
        return result;
    }

    // Фигуры выбираются методом «мешка»
    private PieceShape getNextShape() {
        if (bagIndex >= bag.size()) fillBag();
        PieceShape shape = bag.get(bagIndex);
        bagIndex++;
        return shape;
    }

    private void fillBag() {
        bag = new ArrayList<PieceShape>(shapes);
        Collections.shuffle(bag, random);
        bagIndex = 0;
    }

    // Если набор оказался полностью неподходящим для текущего поля, генератор пытается заменить одну фигуру
    private void replaceWithSuitablePiece(PieceShape[] result, Board board) {
        for (int index = bagIndex; index < bag.size(); index++) {
            PieceShape shape = bag.get(index);
            if (board.hasSpaceFor(shape)) {
                PieceShape delayedShape = result[0];
                result[0] = shape;
                bag.set(index, delayedShape);
                return;
            }
        }

        PieceShape single = shapes.get(0);
        if (board.hasSpaceFor(single)) {
            bag.add(result[0]);
            result[0] = single;
        }
    }

    private boolean hasSuitablePiece(PieceShape[] pieces, Board board) {
        for (PieceShape piece : pieces) {
            if (board.hasSpaceFor(piece)) return true;
        }
        return false;
    }

    private void createShapes() {
        shapes.add(PieceShape.of("single", new int[][]{{0, 0}}));
        shapes.add(PieceShape.of("line 2 horizontal", new int[][]{{0, 0}, {0, 1}}));
        shapes.add(PieceShape.of("line 2 vertical", new int[][]{{0, 0}, {1, 0}}));
        shapes.add(PieceShape.of("line 3 horizontal", new int[][]{{0, 0}, {0, 1}, {0, 2}}));
        shapes.add(PieceShape.of("line 3 vertical", new int[][]{{0, 0}, {1, 0}, {2, 0}}));
        shapes.add(PieceShape.of("line 4 horizontal", new int[][]{
            {0, 0}, {0, 1}, {0, 2}, {0, 3}
        }));
        shapes.add(PieceShape.of("line 4 vertical", new int[][]{
            {0, 0}, {1, 0}, {2, 0}, {3, 0}
        }));
        shapes.add(PieceShape.of("line 5 horizontal", new int[][]{
            {0, 0}, {0, 1}, {0, 2}, {0, 3}, {0, 4}
        }));
        shapes.add(PieceShape.of("line 5 vertical", new int[][]{
            {0, 0}, {1, 0}, {2, 0}, {3, 0}, {4, 0}
        }));
        shapes.add(PieceShape.of("square 2", new int[][]{
            {0, 0}, {0, 1}, {1, 0}, {1, 1}
        }));
        shapes.add(PieceShape.of("square 3", new int[][]{
            {0, 0}, {0, 1}, {0, 2},
            {1, 0}, {1, 1}, {1, 2},
            {2, 0}, {2, 1}, {2, 2}
        }));
        shapes.add(PieceShape.of("corner 1", new int[][]{{0, 0}, {1, 0}, {1, 1}}));
        shapes.add(PieceShape.of("corner 2", new int[][]{{0, 0}, {0, 1}, {1, 0}}));
        shapes.add(PieceShape.of("corner 3", new int[][]{{0, 0}, {0, 1}, {1, 1}}));
        shapes.add(PieceShape.of("corner 4", new int[][]{{0, 1}, {1, 0}, {1, 1}}));
        shapes.add(PieceShape.of("T horizontal", new int[][]{
            {0, 0}, {0, 1}, {0, 2}, {1, 1}
        }));
        shapes.add(PieceShape.of("T vertical", new int[][]{
            {0, 0}, {1, 0}, {1, 1}, {2, 0}
        }));
        shapes.add(PieceShape.of("zigzag horizontal", new int[][]{
            {0, 1}, {0, 2}, {1, 0}, {1, 1}
        }));
        shapes.add(PieceShape.of("zigzag vertical", new int[][]{
            {0, 0}, {1, 0}, {1, 1}, {2, 1}
        }));
        shapes.add(PieceShape.of("large L 1", new int[][]{
            {0, 0}, {1, 0}, {2, 0}, {2, 1}, {2, 2}
        }));
        shapes.add(PieceShape.of("large L 2", new int[][]{
            {0, 0}, {0, 1}, {0, 2}, {1, 0}, {2, 0}
        }));
        shapes.add(PieceShape.of("large L 3", new int[][]{
            {0, 0}, {0, 1}, {0, 2}, {1, 2}, {2, 2}
        }));
        shapes.add(PieceShape.of("large L 4", new int[][]{
            {0, 2}, {1, 2}, {2, 0}, {2, 1}, {2, 2}
        }));
        shapes.add(PieceShape.of("rectangle 2 by 3", new int[][]{
            {0, 0}, {0, 1}, {0, 2},
            {1, 0}, {1, 1}, {1, 2}
        }));
        shapes.add(PieceShape.of("rectangle 3 by 2", new int[][]{
            {0, 0}, {0, 1},
            {1, 0}, {1, 1},
            {2, 0}, {2, 1}
        }));
        shapes.add(PieceShape.of("short L 1", new int[][]{
            {0, 2}, {1, 0}, {1, 1}, {1, 2}
        }));
        shapes.add(PieceShape.of("short L 2", new int[][]{
            {0, 0}, {1, 0}, {2, 0}, {2, 1}
        }));
        shapes.add(PieceShape.of("short L 3", new int[][]{
            {0, 0}, {0, 1}, {0, 2}, {1, 0}
        }));
        shapes.add(PieceShape.of("short L 4", new int[][]{
            {0, 0}, {0, 1}, {1, 1}, {2, 1}
        }));
    }
}
