package com.elbakian.blockflow.input;

import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.elbakian.blockflow.gameplay.GameState;
import com.elbakian.blockflow.gameplay.GameMode;
import com.elbakian.blockflow.model.Board;
import com.elbakian.blockflow.model.PieceShape;
import com.elbakian.blockflow.rendering.GameLayout;

// Обработчик мыши и сенсорного экрана
public class GameInput extends InputAdapter {
    private GameState gameState;
    private Viewport viewport;
    private int selectedPiece = -1;
    private float dragX;
    private float dragY;
    private int previewRow;
    private int previewColumn;
    private boolean previewOnBoard;
    private boolean previewAllowed;

    public GameInput(GameState gameState, Viewport viewport) {
        this.gameState = gameState;
        this.viewport = viewport;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        Vector3 point = getWorldPoint(screenX, screenY);

        if (gameState.getMode() == GameMode.MENU) {
            return handleMenu(point.x, point.y);
        }
        if (gameState.getMode() == GameMode.PAUSED) {
            return handlePause(point.x, point.y);
        }
        if (gameState.getMode() == GameMode.GAME_OVER) {
            return handleGameOver(point.x, point.y);
        }
        if (isInside(point.x, point.y,
            GameLayout.PAUSE_BUTTON_X, GameLayout.PAUSE_BUTTON_Y,
            GameLayout.PAUSE_BUTTON_SIZE, GameLayout.PAUSE_BUTTON_SIZE)) {
            gameState.pauseGame();
            return true;
        }

        for (int index = 0; index < gameState.getPieceCount(); index++) {
            if (!gameState.isPieceUsed(index) && isInsidePiece(index, point.x, point.y)) {
                selectedPiece = index;
                updateDrag(point.x, point.y);
                return true;
            }
        }
        return false;
    }

    private boolean handleMenu(float x, float y) {
        if (isInside(x, y, GameLayout.MENU_BUTTON_X, GameLayout.PLAY_BUTTON_Y,
            GameLayout.MENU_BUTTON_WIDTH, GameLayout.BUTTON_HEIGHT)) {
            gameState.startGame();
            return true;
        }
        if (isInside(x, y, GameLayout.MENU_BUTTON_X, GameLayout.SOUND_BUTTON_Y,
            GameLayout.MENU_BUTTON_WIDTH, GameLayout.BUTTON_HEIGHT)) {
            gameState.toggleSound();
            return true;
        }
        return false;
    }

    private boolean handlePause(float x, float y) {
        if (isDialogButton(x, y, GameLayout.RESUME_BUTTON_Y)) {
            gameState.resumeGame();
        } else if (isDialogButton(x, y, GameLayout.RESTART_BUTTON_Y)) {
            gameState.startGame();
        } else if (isDialogButton(x, y, GameLayout.DIALOG_MENU_BUTTON_Y)) {
            gameState.openMenu();
        } else {
            return false;
        }
        return true;
    }

    private boolean handleGameOver(float x, float y) {
        if (isDialogButton(x, y, GameLayout.RESTART_BUTTON_Y)) {
            gameState.startGame();
        } else if (isDialogButton(x, y, GameLayout.DIALOG_MENU_BUTTON_Y)) {
            gameState.openMenu();
        } else {
            return false;
        }
        return true;
    }

    private boolean isDialogButton(float x, float y, float buttonY) {
        return isInside(x, y, GameLayout.MENU_BUTTON_X, buttonY,
            GameLayout.MENU_BUTTON_WIDTH, GameLayout.BUTTON_HEIGHT);
    }

    private boolean isInside(float x, float y, float left, float bottom,
                             float width, float height) {
        return x >= left && x <= left + width
            && y >= bottom && y <= bottom + height;
    }

    // Перетаскивание
    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        if (selectedPiece == -1) return false;

        Vector3 point = getWorldPoint(screenX, screenY);
        updateDrag(point.x, point.y);
        return true;
    }

    // Отпускание
    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        if (selectedPiece == -1) return false;

        Vector3 point = getWorldPoint(screenX, screenY);
        updateDrag(point.x, point.y);
        if (previewAllowed) {
            gameState.placePiece(selectedPiece, previewRow, previewColumn);
        }

        selectedPiece = -1;
        previewOnBoard = false;
        previewAllowed = false;
        return true;
    }

    // Экранные координаты переводятся в координаты игрового мира
    private Vector3 getWorldPoint(int screenX, int screenY) {
        Vector3 point = new Vector3(screenX, screenY, 0);
        viewport.unproject(point);
        return point;
    }

    private boolean isInsidePiece(int index, float x, float y) {
        PieceShape piece = gameState.getPiece(index);
        float width = GameLayout.getPieceWidth(
            piece, GameLayout.PREVIEW_CELL, GameLayout.PREVIEW_GAP
        );
        float height = GameLayout.getPieceHeight(
            piece, GameLayout.PREVIEW_CELL, GameLayout.PREVIEW_GAP
        );
        float startX = GameLayout.getPieceCenter(index) - width / 2;
        float startY = 175 - height / 2;
        return x >= startX && x <= startX + width
            && y >= startY && y <= startY + height;
    }

    // Расчёт клетки поля
    private void updateDrag(float x, float y) {
        dragX = x;
        dragY = y;

        PieceShape piece = gameState.getPiece(selectedPiece);
        float width = GameLayout.getPieceWidth(
            piece, GameLayout.CELL_SIZE, GameLayout.CELL_GAP
        );
        float height = GameLayout.getPieceHeight(
            piece, GameLayout.CELL_SIZE, GameLayout.CELL_GAP
        );
        float wantedLeft = dragX - width / 2;
        float wantedTopCellY = dragY + GameLayout.DRAG_OFFSET
            + height / 2 - GameLayout.CELL_SIZE;
        float boardStartX = GameLayout.BOARD_X + 11;
        float boardTopCellY = GameLayout.BOARD_Y + 11
            + (Board.SIZE - 1) * (GameLayout.CELL_SIZE + GameLayout.CELL_GAP);

        previewColumn = Math.round(
            (wantedLeft - boardStartX) / (GameLayout.CELL_SIZE + GameLayout.CELL_GAP)
        );
        previewRow = Math.round(
            (boardTopCellY - wantedTopCellY) / (GameLayout.CELL_SIZE + GameLayout.CELL_GAP)
        );

        previewOnBoard = previewRow >= 0 && previewColumn >= 0
            && previewRow + piece.getHeight() <= Board.SIZE
            && previewColumn + piece.getWidth() <= Board.SIZE;
        previewAllowed = previewOnBoard
            && gameState.getBoard().canPlace(piece, previewRow, previewColumn);
    }

    public int getSelectedPiece() {
        return selectedPiece;
    }

    public float getDragX() {
        return dragX;
    }

    public float getDragY() {
        return dragY;
    }

    public int getPreviewRow() {
        return previewRow;
    }

    public int getPreviewColumn() {
        return previewColumn;
    }

    public boolean isPreviewOnBoard() {
        return previewOnBoard;
    }

    public boolean isPreviewAllowed() {
        return previewAllowed;
    }
}
