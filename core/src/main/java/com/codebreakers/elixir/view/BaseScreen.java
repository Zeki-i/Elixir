package com.codebreakers.elixir.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.codebreakers.elixir.ElixirGame;

public abstract class BaseScreen extends ScreenAdapter {
    public static final float WIDTH = 1280f;
    public static final float HEIGHT = 800f;

    protected ElixirGame game;
    protected Assets assets;
    protected Stage stage;

    public BaseScreen(ElixirGame game) {
        this.game = game;
        this.assets = game.getAssets();
        this.stage = new Stage(new FitViewport(WIDTH, HEIGHT));
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);
        game.getMusicPlayer().play(getMusicFile());
    }

    protected String getMusicFile() {
        return MusicPlayer.MENU;
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.06f, 0.03f, 0.11f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void hide() {
        if (Gdx.input.getInputProcessor() == stage) {
            Gdx.input.setInputProcessor(null);
        }
    }

    @Override
    public void dispose() {
        stage.dispose();
    }
}
