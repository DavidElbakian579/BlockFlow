package com.elbakian.blockflow.service;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

// Сохраняет рекорд и настройки звука на устройстве.
public class PreferencesService {
    private Preferences preferences;

    public PreferencesService() {
        preferences = Gdx.app.getPreferences("block-flow-settings");
    }

    public int getBestScore() {
        return preferences.getInteger("bestScore", 0);
    }

    public void saveBestScore(int score) {
        preferences.putInteger("bestScore", score);
        preferences.flush();
    }

    public boolean isSoundEnabled() {
        return preferences.getBoolean("soundEnabled", true);
    }

    public void setSoundEnabled(boolean enabled) {
        preferences.putBoolean("soundEnabled", enabled);
        preferences.flush();
    }

    public void addPlayedGame() {
        int games = preferences.getInteger("gamesPlayed", 0);
        preferences.putInteger("gamesPlayed", games + 1);
        preferences.flush();
    }
}
