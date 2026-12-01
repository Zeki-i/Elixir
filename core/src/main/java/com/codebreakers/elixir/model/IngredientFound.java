package com.codebreakers.elixir.model;

public class IngredientFound implements TileOutcome {
    private IngredientType ingredient;
    private int amount;

    public IngredientFound(IngredientType ingredient, int amount) {
        this.ingredient = ingredient;
        this.amount = amount;
    }

    @Override
    public void apply(ExplorationTrip trip) {
        trip.addFinding(ingredient, amount);
    }

    @Override
    public String getDescription() {
        return "You found " + amount + " " + ingredient.getDisplayName() + "!";
    }

    public IngredientType getIngredient() {
        return ingredient;
    }

    public int getAmount() {
        return amount;
    }
}
