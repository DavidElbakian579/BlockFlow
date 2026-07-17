package com.elbakian.blockflow.service;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;

// звуки и вибрация
public class AudioService {
    private PreferencesService preferencesService;
    private Sound placeSound;
    private Sound clearSound;
    private Sound gameOverSound;

    public AudioService(PreferencesService preferencesService) {
        this.preferencesService = preferencesService;
        placeSound = Gdx.audio.newSound(Gdx.files.internal("place.wav"));
        clearSound = Gdx.audio.newSound(Gdx.files.internal("clear.wav"));
        gameOverSound = Gdx.audio.newSound(Gdx.files.internal("game-over.wav"));
    }

    public void playPlace() {
        if (preferencesService.isSoundEnabled()) placeSound.play(0.35f);
        vibrate(18);
    }

    public void playClear() {
        if (preferencesService.isSoundEnabled()) clearSound.play(0.45f);
        vibrate(45);
    }

    public void playGameOver() {
        if (preferencesService.isSoundEnabled()) gameOverSound.play(0.45f);
        vibrate(90);
    }

    private void vibrate(int milliseconds) {
        if (Gdx.app.getType() == Application.ApplicationType.Android) {
            Gdx.input.vibrate(milliseconds);
        }
    }

    public void dispose() {
        placeSound.dispose();
        clearSound.dispose();
        gameOverSound.dispose();
    }
}
