package com.elbakian.blockflow.rendering;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.elbakian.blockflow.gameplay.GameState;
import com.elbakian.blockflow.gameplay.GameMode;
import com.elbakian.blockflow.input.GameInput;
import com.elbakian.blockflow.model.Board;
import com.elbakian.blockflow.model.CellPosition;
import com.elbakian.blockflow.model.PieceShape;

// Отрисовка поля, фигур и текста
public class GameRenderer {
    private GameState gameState;
    private GameInput gameInput;
    private OrthographicCamera camera;
    private ShapeRenderer shapeRenderer;
    private SpriteBatch batch;
    private BitmapFont font;
    private ParticleSystem particleSystem;
    private int shownEffectNumber;

    public GameRenderer(GameState gameState, GameInput gameInput, OrthographicCamera camera) {
        this.gameState = gameState;
        this.gameInput = gameInput;
        this.camera = camera;
        shapeRenderer = new ShapeRenderer();
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(2.2f);
        particleSystem = new ParticleSystem();
        shownEffectNumber = gameState.getEffectNumber();
    }

    // Главный метод
    public void render() {
        ScreenUtils.clear(0.04f, 0.06f, 0.13f, 1);
        updateParticles();

        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        if (gameState.getMode() == GameMode.MENU) {
            drawMenuShapes();
        } else {
            drawBoard();
            drawPieces();
            drawDraggedPiece();
            particleSystem.draw(shapeRenderer);

            if (gameState.getMode() == GameMode.PLAYING) drawPauseButton();
            if (gameState.getMode() == GameMode.PAUSED) drawPauseDialog();
            if (gameState.getMode() == GameMode.GAME_OVER) drawGameOverDialog();
        }
        shapeRenderer.end();

        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        if (gameState.getMode() == GameMode.MENU) drawMenuText();
        else drawGameText();
        batch.end();
    }

    private void updateParticles() {
        particleSystem.update(Math.min(Gdx.graphics.getDeltaTime(), 0.05f));
        if (shownEffectNumber == gameState.getEffectNumber()) return;

        shownEffectNumber = gameState.getEffectNumber();
        float x = GameLayout.BOARD_X + 11 + gameState.getLastMoveColumn()
            * (GameLayout.CELL_SIZE + GameLayout.CELL_GAP) + GameLayout.CELL_SIZE / 2;
        float y = GameLayout.BOARD_Y + 11
            + (Board.SIZE - 1 - gameState.getLastMoveRow())
            * (GameLayout.CELL_SIZE + GameLayout.CELL_GAP) + GameLayout.CELL_SIZE / 2;
        particleSystem.createBurst(x, y, gameState.getLastClearedLineCount() > 0);
    }

    private void drawMenuShapes() {
        drawButton(GameLayout.PLAY_BUTTON_Y);
        drawButton(GameLayout.SOUND_BUTTON_Y);

        shapeRenderer.setColor(0.20f, 0.78f, 0.82f, 1);
        shapeRenderer.rect(250, 970, 65, 65);
        shapeRenderer.setColor(0.55f, 0.38f, 0.92f, 1);
        shapeRenderer.rect(325, 970, 65, 65);
        shapeRenderer.setColor(0.98f, 0.60f, 0.22f, 1);
        shapeRenderer.rect(400, 970, 65, 65);
    }

    private void drawPauseButton() {
        shapeRenderer.setColor(0.12f, 0.17f, 0.29f, 1);
        shapeRenderer.rect(
            GameLayout.PAUSE_BUTTON_X, GameLayout.PAUSE_BUTTON_Y,
            GameLayout.PAUSE_BUTTON_SIZE, GameLayout.PAUSE_BUTTON_SIZE
        );
        shapeRenderer.setColor(0.50f, 0.68f, 0.85f, 1);
        shapeRenderer.rect(GameLayout.PAUSE_BUTTON_X + 17,
            GameLayout.PAUSE_BUTTON_Y + 14, 8, 32);
        shapeRenderer.rect(GameLayout.PAUSE_BUTTON_X + 35,
            GameLayout.PAUSE_BUTTON_Y + 14, 8, 32);
    }

    private void drawPauseDialog() {
        drawDialogBackground();
        drawButton(GameLayout.RESUME_BUTTON_Y);
        drawButton(GameLayout.RESTART_BUTTON_Y);
        drawButton(GameLayout.DIALOG_MENU_BUTTON_Y);
    }

    private void drawGameOverDialog() {
        drawDialogBackground();
        drawButton(GameLayout.RESTART_BUTTON_Y);
        drawButton(GameLayout.DIALOG_MENU_BUTTON_Y);
    }

    private void drawDialogBackground() {
        shapeRenderer.setColor(0.05f, 0.08f, 0.16f, 1);
        shapeRenderer.rect(
            GameLayout.DIALOG_X, GameLayout.DIALOG_Y,
            GameLayout.DIALOG_WIDTH, GameLayout.DIALOG_HEIGHT
        );
    }

    private void drawButton(float y) {
        shapeRenderer.setColor(0.12f, 0.24f, 0.38f, 1);
        shapeRenderer.rect(
            GameLayout.MENU_BUTTON_X, y,
            GameLayout.MENU_BUTTON_WIDTH, GameLayout.BUTTON_HEIGHT
        );
    }

    private void drawMenuText() {
        font.setColor(Color.WHITE);
        font.draw(batch, "BLOCK FLOW", 245, 920);
        font.setColor(0.50f, 0.68f, 0.85f, 1);
        font.draw(batch, "CALM BLOCK PUZZLE", 190, 830);
        font.draw(batch, "BEST  " + gameState.getBestScore(), 265, 740);

        font.setColor(Color.WHITE);
        font.draw(batch, "PLAY", 310, GameLayout.PLAY_BUTTON_Y + 58);
        String soundText = gameState.isSoundEnabled() ? "SOUND  ON" : "SOUND  OFF";
        font.draw(batch, soundText, 260, GameLayout.SOUND_BUTTON_Y + 58);
    }

    private void drawGameText() {
        font.setColor(Color.WHITE);
        font.draw(batch, "BLOCK FLOW", 40, 1200);
        font.setColor(0.50f, 0.68f, 0.85f, 1);
        font.draw(batch, "SCORE  " + gameState.getScore(), 40, 1115);
        font.draw(batch, "BEST  " + gameState.getBestScore(), 440, 1115);

        if (gameState.getCombo() > 1 && gameState.getMode() == GameMode.PLAYING) {
            font.setColor(0.98f, 0.60f, 0.22f, 1);
            font.draw(batch, "COMBO x" + gameState.getCombo(), 260, 340);
        }
        if (gameState.getMode() == GameMode.PAUSED) drawPauseText();
        if (gameState.getMode() == GameMode.GAME_OVER) drawGameOverText();
    }

    private void drawPauseText() {
        font.setColor(Color.WHITE);
        font.draw(batch, "PAUSED", 290, 835);
        font.draw(batch, "RESUME", 285, GameLayout.RESUME_BUTTON_Y + 58);
        font.draw(batch, "RESTART", 275, GameLayout.RESTART_BUTTON_Y + 58);
        font.draw(batch, "MENU", 310, GameLayout.DIALOG_MENU_BUTTON_Y + 58);
    }

    private void drawGameOverText() {
        font.setColor(Color.WHITE);
        font.draw(batch, "GAME OVER", 260, 835);
        font.setColor(0.50f, 0.68f, 0.85f, 1);
        font.draw(batch, "SCORE  " + gameState.getScore(), 270, 755);
        if (gameState.isNewBestScore()) {
            font.setColor(0.98f, 0.60f, 0.22f, 1);
            font.draw(batch, "NEW BEST!", 265, 695);
        }
        font.setColor(Color.WHITE);
        font.draw(batch, "RESTART", 275, GameLayout.RESTART_BUTTON_Y + 58);
        font.draw(batch, "MENU", 310, GameLayout.DIALOG_MENU_BUTTON_Y + 58);
    }

    // Поле рисуется двойным циклом
    private void drawBoard() {
        shapeRenderer.setColor(0.08f, 0.12f, 0.23f, 1);
        shapeRenderer.rect(
            GameLayout.BOARD_X, GameLayout.BOARD_Y,
            GameLayout.BOARD_SIZE, GameLayout.BOARD_SIZE
        );

        float startX = GameLayout.BOARD_X + 11;
        float startY = GameLayout.BOARD_Y + 11;
        for (int row = 0; row < Board.SIZE; row++) {
            for (int column = 0; column < Board.SIZE; column++) {
                float x = startX + column * (GameLayout.CELL_SIZE + GameLayout.CELL_GAP);
                float y = startY + (Board.SIZE - 1 - row)
                    * (GameLayout.CELL_SIZE + GameLayout.CELL_GAP);

                if (gameState.getBoard().isOccupied(row, column)) {
                    shapeRenderer.setColor(0.20f, 0.78f, 0.82f, 1);
                } else {
                    shapeRenderer.setColor(0.12f, 0.17f, 0.29f, 1);
                }
                shapeRenderer.rect(x, y, GameLayout.CELL_SIZE, GameLayout.CELL_SIZE);
            }
        }
    }

    private void drawPieces() {
        for (int index = 0; index < gameState.getPieceCount(); index++) {
            if (gameState.isPieceUsed(index) || gameInput.getSelectedPiece() == index) continue;

            PieceShape piece = gameState.getPiece(index);
            float width = GameLayout.getPieceWidth(
                piece, GameLayout.PREVIEW_CELL, GameLayout.PREVIEW_GAP
            );
            float height = GameLayout.getPieceHeight(
                piece, GameLayout.PREVIEW_CELL, GameLayout.PREVIEW_GAP
            );
            float startX = GameLayout.getPieceCenter(index) - width / 2;
            float startY = 175 - height / 2;
            setPieceColor(index);
            drawShape(piece, startX, startY, GameLayout.PREVIEW_CELL, GameLayout.PREVIEW_GAP);
        }
    }

    // проверяем допустимость позиции
    private void drawDraggedPiece() {
        int index = gameInput.getSelectedPiece();
        if (index == -1) return;

        PieceShape piece = gameState.getPiece(index);
        float startX;
        float startY;

        if (gameInput.isPreviewOnBoard()) {
            startX = GameLayout.BOARD_X + 11 + gameInput.getPreviewColumn()
                * (GameLayout.CELL_SIZE + GameLayout.CELL_GAP);
            startY = GameLayout.BOARD_Y + 11
                + (Board.SIZE - gameInput.getPreviewRow() - piece.getHeight())
                * (GameLayout.CELL_SIZE + GameLayout.CELL_GAP);

            if (gameInput.isPreviewAllowed()) {
                shapeRenderer.setColor(0.32f, 0.85f, 0.58f, 1);
            } else {
                shapeRenderer.setColor(0.95f, 0.28f, 0.32f, 1);
            }
        } else {
            float width = GameLayout.getPieceWidth(
                piece, GameLayout.CELL_SIZE, GameLayout.CELL_GAP
            );
            float height = GameLayout.getPieceHeight(
                piece, GameLayout.CELL_SIZE, GameLayout.CELL_GAP
            );
            startX = gameInput.getDragX() - width / 2;
            startY = gameInput.getDragY() + GameLayout.DRAG_OFFSET - height / 2;
            setPieceColor(index);
        }

        drawShape(piece, startX, startY, GameLayout.CELL_SIZE, GameLayout.CELL_GAP);
    }

    // Отдельная фигура рисуется по списку клеток
    private void drawShape(PieceShape piece, float startX, float startY,
                           float cellSize, float gap) {
        for (CellPosition cell : piece.getCells()) {
            float x = startX + cell.getColumn() * (cellSize + gap);
            float y = startY + (piece.getHeight() - 1 - cell.getRow()) * (cellSize + gap);
            shapeRenderer.rect(x, y, cellSize, cellSize);
        }
    }

    private void setPieceColor(int index) {
        if (index == 0) {
            shapeRenderer.setColor(0.55f, 0.38f, 0.92f, 1);
        } else if (index == 1) {
            shapeRenderer.setColor(0.98f, 0.60f, 0.22f, 1);
        } else {
            shapeRenderer.setColor(0.22f, 0.72f, 0.95f, 1);
        }
    }

    public void dispose() {
        shapeRenderer.dispose();
        batch.dispose();
        font.dispose();
    }
}
