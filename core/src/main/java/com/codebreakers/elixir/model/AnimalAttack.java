package com.codebreakers.elixir.model;

public class AnimalAttack implements TileOutcome {

    @Override
    public void apply(ExplorationTrip trip) {
        trip.handleAnimalAttack();
    }

    @Override
    public String getDescription() {
        return "An animal attacked you! You lost today's findings and the trip is over.";
    }
}
