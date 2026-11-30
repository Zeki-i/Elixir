package com.codebreakers.elixir.controller;

import com.codebreakers.elixir.ElixirGame;
import com.codebreakers.elixir.model.Customer;
import com.codebreakers.elixir.model.GameSession;
import com.codebreakers.elixir.model.GameStatus;
import com.codebreakers.elixir.model.PotionType;

public class ShopController {
    private ElixirGame game;

    public ShopController(ElixirGame game) {
        this.game = game;
    }

    private GameSession session() {
        return game.getSession();
    }

    public boolean sell(Customer customer) {
        return session().sellPotion(customer);
    }

    public boolean brew(PotionType potion) {
        return session().brewPotion(potion);
    }

    public boolean saveGame() {
        return game.getSaveManager().save(session());
    }

    public boolean unlockNextLayer() {
        return session().unlockNextLayer();
    }

    public void goToForest() {
        if (session().startExploration() != null) {
            game.showForest();
        }
    }

    public boolean endDay() {
        session().endDay();
        if (session().getStatus() == GameStatus.LOST) {
            game.showEndGame(false);
            return false;
        }
        return true;
    }
}

