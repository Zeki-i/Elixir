package com.codebreakers.elixir.model;

public class EmptyTile implements TileOutcome {

    @Override
    public void apply(ExplorationTrip trip) {
        // Nothing happens: the energy was already spent in searchTile.
    }

    @Override
    public String getDescription() {
        return "Nothing here. The tile was empty.";
    }
}
