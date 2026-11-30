package com.codebreakers.elixir.controller;

import com.badlogic.gdx.Gdx;
import com.codebreakers.elixir.ElixirGame;
import com.codebreakers.elixir.model.GameSession;

public class MenuController {
    private ElixirGame game;

    public MenuController(ElixirGame game) {
        this.game = game;
    }

    public void newGame() {
        GameSession session = new GameSession();
        session.startNewGame();
        game.setSession(session);
        game.showShop();
    }

    public boolean loadGame() {
        GameSession session = game.getSaveManager().load();
        if (session == null) {
            return false;
        }
        game.setSession(session);
        game.showShop();
        return true;
    }

    public boolean hasSave() {
        return game.getSaveManager().hasSave();
    }

    public void openLore() {
        game.showLore();
    }

    public void backToMainMenu() {
        game.setSession(null);
        game.showMainMenu();
    }

    public void quit() {
        Gdx.app.exit();
    }
}
