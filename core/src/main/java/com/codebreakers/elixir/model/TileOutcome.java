package com.codebreakers.elixir.model;

public interface TileOutcome {
    void apply(ExplorationTrip trip);

    String getDescription();
}
