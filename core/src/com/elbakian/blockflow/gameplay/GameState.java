package com.elbakian.blockflow.gameplay;

import com.elbakian.blockflow.model.Board;
import com.elbakian.blockflow.model.PieceShape;
import com.elbakian.blockflow.model.PlacementResult;
import com.elbakian.blockflow.service.PreferencesService;
import com.elbakian.blockflow.service.AudioService;

// данный класс хранит состояние игры и выполняет игровые действия
public class GameState {
    private Board board;
    private PieceShape[] pieces;
    private boolean[] usedPieces;
    private PieceGenerator pieceGenerator;
    private ScoreSystem scoreSystem;
    private PreferencesService preferencesService;
    private AudioService audioService;
    private GameMode mode;
    private boolean newBestScore;
    private int effectNumber;
    private int lastMoveRow;
    private int lastMoveColumn;
    private int lastClearedLineCount;

    public GameState(PreferencesService preferencesService, AudioService audioService) {
        this.preferencesService = preferencesService;
        this.audioService = audioService;
        pieceGenerator = new PieceGenerator();
        scoreSystem = new ScoreSystem();
        board = new Board();
        createPieces();
        mode = GameMode.MENU;
    }

    // Создание трёх фигур
    private void createPieces() {
        pieces = pieceGenerator.createSet(board);
        usedPieces = new boolean[3];
    }

//    Главный метод класса
//    1 Проверяется режим игры.
//    2 Проверяется, не использована ли фигура.
//    3 Проверяется допустимость позиции.
//    4 Фигура устанавливается.
//    5 Начисляются очки.
//    6 Запоминается место для визуального эффекта.
//    7 Воспроизводится звук.
//    8 Фигура отмечается использованной.
//    9 После трёх фигур создаётся новый набор.
//    10 Проверяется наличие следующего хода.
    public boolean placePiece(int index, int row, int column) {
        if (mode != GameMode.PLAYING || usedPieces[index]
            || !board.canPlace(pieces[index], row, column)) {
            return false;
        }

        PlacementResult result = board.place(pieces[index], row, column);
        scoreSystem.addMove(result);
        lastMoveRow = row + pieces[index].getHeight() / 2;
        lastMoveColumn = column + pieces[index].getWidth() / 2;
        lastClearedLineCount = result.getClearedLineCount();
        effectNumber++;

        if (lastClearedLineCount > 0) audioService.playClear();
        else audioService.playPlace();
        usedPieces[index] = true;

        if (allPiecesUsed()) {
            createPieces();
        }
        if (!hasAvailableMove()) {
            finishGame();
        }
        return true;
    }

    // Завершение партии
    private void finishGame() {
        mode = GameMode.GAME_OVER;
        audioService.playGameOver();
        if (scoreSystem.getScore() > preferencesService.getBestScore()) {
            preferencesService.saveBestScore(scoreSystem.getScore());
            newBestScore = true;
        }
    }

    // Проверка конца игры
    private boolean hasAvailableMove() {
        for (int index = 0; index < pieces.length; index++) {
            if (!usedPieces[index] && board.hasSpaceFor(pieces[index])) {
                return true;
            }
        }
        return false;
    }

    private boolean allPiecesUsed() {
        for (boolean used : usedPieces) {
            if (!used) {
                return false;
            }
        }
        return true;
    }

    // Начало новой партии
    public void startGame() {
        board = new Board();
        scoreSystem.reset();
        newBestScore = false;
        createPieces();
        mode = GameMode.PLAYING;
        preferencesService.addPlayedGame();
    }

    // Управление режимами
    public void pauseGame() {
        if (mode == GameMode.PLAYING) mode = GameMode.PAUSED;
    }

    public void resumeGame() {
        if (mode == GameMode.PAUSED) mode = GameMode.PLAYING;
    }

    public void openMenu() {
        mode = GameMode.MENU;
    }

    public void toggleSound() {
        preferencesService.setSoundEnabled(!preferencesService.isSoundEnabled());
    }



    // геттеры - через них отрисовщик получает поле, фигуры, очки и текущий режим, не обращаясь напрямую к внутренним полям
    public Board getBoard() {
        return board;
    }

    public PieceShape getPiece(int index) {
        return pieces[index];
    }

    public int getPieceCount() {
        return pieces.length;
    }

    public boolean isPieceUsed(int index) {
        return usedPieces[index];
    }

    public int getScore() {
        return scoreSystem.getScore();
    }

    public int getCombo() {
        return scoreSystem.getCombo();
    }

    public boolean isGameOver() {
        return mode == GameMode.GAME_OVER;
    }

    public GameMode getMode() {
        return mode;
    }

    public int getBestScore() {
        return preferencesService.getBestScore();
    }

    public boolean isNewBestScore() {
        return newBestScore;
    }

    public boolean isSoundEnabled() {
        return preferencesService.isSoundEnabled();
    }

    public int getEffectNumber() {
        return effectNumber;
    }

    public int getLastMoveRow() {
        return lastMoveRow;
    }

    public int getLastMoveColumn() {
        return lastMoveColumn;
    }

    public int getLastClearedLineCount() {
        return lastClearedLineCount;
    }
}
