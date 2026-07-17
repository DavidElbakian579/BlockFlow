package com.elbakian.blockflow.rendering;

import com.elbakian.blockflow.model.PieceShape;

// координаты поля и кнопок
public class GameLayout {
    public static final float WORLD_WIDTH = 720;
    public static final float WORLD_HEIGHT = 1280;
    public static final float BOARD_X = 40;
    public static final float BOARD_Y = 390;
    public static final float BOARD_SIZE = 640;
    public static final float CELL_SIZE = 72;
    public static final float CELL_GAP = 6;
    public static final float PREVIEW_CELL = 42;
    public static final float PREVIEW_GAP = 4;
    public static final float DRAG_OFFSET = 100;

    public static final float MENU_BUTTON_X = 180;
    public static final float MENU_BUTTON_WIDTH = 360;
    public static final float BUTTON_HEIGHT = 90;
    public static final float PLAY_BUTTON_Y = 570;
    public static final float SOUND_BUTTON_Y = 430;

    public static final float PAUSE_BUTTON_X = 625;
    public static final float PAUSE_BUTTON_Y = 1135;
    public static final float PAUSE_BUTTON_SIZE = 60;

    public static final float DIALOG_X = 90;
    public static final float DIALOG_Y = 430;
    public static final float DIALOG_WIDTH = 540;
    public static final float DIALOG_HEIGHT = 470;
    public static final float RESUME_BUTTON_Y = 650;
    public static final float RESTART_BUTTON_Y = 540;
    public static final float DIALOG_MENU_BUTTON_Y = 430;

    public static float getPieceCenter(int index) {
        if (index == 0) return 140;
        if (index == 1) return 360;
        return 580;
    }

    public static float getPieceWidth(PieceShape piece, float cellSize, float gap) {
        return piece.getWidth() * cellSize + (piece.getWidth() - 1) * gap;
    }

    public static float getPieceHeight(PieceShape piece, float cellSize, float gap) {
        return piece.getHeight() * cellSize + (piece.getHeight() - 1) * gap;
    }
}
