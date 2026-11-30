package com.codebreakers.elixir.controller;

import com.codebreakers.elixir.ElixirGame;
import com.codebreakers.elixir.model.ExplorationTrip;
import com.codebreakers.elixir.model.Forest;
import com.codebreakers.elixir.model.GameSession;
import com.codebreakers.elixir.model.TileOutcome;

public class ForestController {
    private ElixirGame game;

    public ForestController(ElixirGame game) {
        this.game = game;
    }

    private GameSession session() {
        return game.getSession();
    }

    public TileOutcome searchTile(int row, int col) {
        ExplorationTrip trip = session().getCurrentTrip();
        if (trip == null) {
            return null;
        }
        return trip.searchTile(row, col);
    }

    public boolean switchLayer(int index) {
        return session().getForest().switchToLayer(index);
    }

    public boolean unlockNextLayer() {
        Forest forest = session().getForest();
        if (!session().unlockNextLayer()) {
            return false;
        }
        forest.switchToLayer(forest.getUnlockedLayerCount() - 1);
        return true;
    }

    public void returnToShop() {
        session().returnToShop();
        game.showShop();
    }

    public boolean buyStone() {
        if (!session().buyPhilosophersStone()) {
            return false;
        }
        session().returnToShop();
        game.showEndGame(true);
        return true;
    }
}
