package com.codebreakers.elixir;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.codebreakers.elixir.controller.ForestController;
import com.codebreakers.elixir.controller.MenuController;
import com.codebreakers.elixir.controller.ShopController;
import com.codebreakers.elixir.model.GameSession;
import com.codebreakers.elixir.save.SaveManager;
import com.codebreakers.elixir.view.AlchemyShopScreen;
import com.codebreakers.elixir.view.Assets;
import com.codebreakers.elixir.view.EndGameScreen;
import com.codebreakers.elixir.view.ForestScreen;
import com.codebreakers.elixir.view.LoreScreen;
import com.codebreakers.elixir.view.MainMenuScreen;
import com.codebreakers.elixir.view.MusicPlayer;

// Oyunun ana sinifi: ortak nesneleri tutar ve ekranlar arasi gecisi yonetir.
public class ElixirGame extends Game {
    private Assets assets;
    private SaveManager saveManager;
    private GameSession session;
    private MusicPlayer musicPlayer;

    private MenuController menuController;
    private ShopController shopController;
    private ForestController forestController;

    @Override
    public void create() {
        assets = new Assets();
        assets.load();
        saveManager = new SaveManager();
        musicPlayer = new MusicPlayer();

        menuController = new MenuController(this);
        shopController = new ShopController(this);
        forestController = new ForestController(this);

        setScreen(new MainMenuScreen(this));
    }

    // Ekran degisimi bir sonraki kareye ertelenir; eski ekran ondan sonra kapatilir.
    private void changeScreen(final Screen newScreen) {
        Gdx.app.postRunnable(new Runnable() {
            @Override
            public void run() {
                Screen old = getScreen();
                setScreen(newScreen);
                if (old != null) {
                    old.dispose();
                }
            }
        });
    }

    public void showMainMenu() {
        changeScreen(new MainMenuScreen(this));
    }

    public void showLore() {
        changeScreen(new LoreScreen(this));
    }

    public void showShop() {
        changeScreen(new AlchemyShopScreen(this));
    }

    public void showForest() {
        changeScreen(new ForestScreen(this));
    }

    public void showEndGame(boolean won) {
        changeScreen(new EndGameScreen(this, won));
    }

    public Assets getAssets() {
        return assets;
    }

    public MusicPlayer getMusicPlayer() {
        return musicPlayer;
    }

    public SaveManager getSaveManager() {
        return saveManager;
    }

    public GameSession getSession() {
        return session;
    }

    public void setSession(GameSession session) {
        this.session = session;
    }

    public MenuController getMenuController() {
        return menuController;
    }

    public ShopController getShopController() {
        return shopController;
    }

    public ForestController getForestController() {
        return forestController;
    }

    @Override
    public void dispose() {
        if (getScreen() != null) {
            getScreen().dispose();
        }
        musicPlayer.dispose();
        assets.dispose();
    }
}
