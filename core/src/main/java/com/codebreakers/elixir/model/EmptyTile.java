package com.codebreakers.elixir.model;

public class EmptyTile implements TileOutcome {

    @Override
    public void apply(ExplorationTrip trip) {
    }

    @Override
    public String getDescription() {
        return "Nothing here. The tile was empty.";
    }
}
