package com.elbakian.blockflow;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.elbakian.blockflow.gameplay.GameState;
import com.elbakian.blockflow.input.GameInput;
import com.elbakian.blockflow.rendering.GameLayout;
import com.elbakian.blockflow.rendering.GameRenderer;
import com.elbakian.blockflow.service.PreferencesService;
import com.elbakian.blockflow.service.AudioService;

// Отвечает за жизненный цикл приложения
public class BlockFlowGame extends ApplicationAdapter {
    private OrthographicCamera camera;
    private FitViewport viewport;
    private GameRenderer renderer;
    private AudioService audioService;

    @Override
    public void create() {
        camera = new OrthographicCamera();
        viewport = new FitViewport(GameLayout.WORLD_WIDTH, GameLayout.WORLD_HEIGHT, camera);

        PreferencesService preferencesService = new PreferencesService();
        audioService = new AudioService(preferencesService);
        GameState gameState = new GameState(preferencesService, audioService);
        GameInput gameInput = new GameInput(gameState, viewport);
        renderer = new GameRenderer(gameState, gameInput, camera);

        Gdx.input.setInputProcessor(gameInput);
    }

    @Override
    public void render() {
        camera.update();
        renderer.render();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void dispose() {
        renderer.dispose();
        audioService.dispose();
    }
}
