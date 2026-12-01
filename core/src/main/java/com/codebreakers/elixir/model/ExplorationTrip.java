package com.codebreakers.elixir.model;

import java.util.EnumMap;
import java.util.Map;
import java.util.Random;

public class ExplorationTrip {
    private Forest forest;
    private Player player;
    private Random random;
    private Map<IngredientType, Integer> findings;
    private boolean active;
    private TripEndReason endReason;

    public ExplorationTrip(Forest forest, Player player, Random random) {
        this.forest = forest;
        this.player = player;
        this.random = random;
        this.findings = new EnumMap<>(IngredientType.class);
        this.active = true;
        this.endReason = null;
    }

    public boolean canSearchTile(int row, int col) {
        if (!active) {
            return false;
        }
        if (player.getEnergy().isEmpty()) {
            return false;
        }
        ForestLayer layer = forest.getCurrentLayer();
        SearchGrid grid = layer.getGrid();
        if (!grid.isInside(row, col)) {
            return false;
        }
        Tile tile = grid.getTile(row, col);
        return grid.isSelectable(tile, layer.getCharacterRow(), layer.getCharacterCol());
    }

    public TileOutcome searchTile(int row, int col) {
        if (!canSearchTile(row, col)) {
            return null;
        }
        player.getEnergy().consume();

        ForestLayer layer = forest.getCurrentLayer();
        layer.moveCharacterTo(row, col);

        TileOutcome outcome = layer.getDropTable().rollOutcome(random);
        layer.getGrid().getTile(row, col).reveal(outcome);
        outcome.apply(this);

        if (active && player.getEnergy().isEmpty()) {
            endTrip(TripEndReason.OUT_OF_ENERGY);
        }
        return outcome;
    }

    public boolean switchLayer(int layerNumber) {
        return forest.switchToLayer(layerNumber - 1);
    }

    public void addFinding(IngredientType ingredient, int amount) {
        if (findings.containsKey(ingredient)) {
            findings.put(ingredient, findings.get(ingredient) + amount);
        } else {
            findings.put(ingredient, amount);
        }
    }

    public void handleAnimalAttack() {
        findings.clear();
        player.getEnergy().drainAll();
        endTrip(TripEndReason.ANIMAL_ATTACK);
    }

    public void returnToShop() {
        endTrip(TripEndReason.RETURNED_TO_SHOP);
    }

    public void endTrip(TripEndReason reason) {
        if (!active) {
            return;
        }
        active = false;
        endReason = reason;
        if (reason != TripEndReason.ANIMAL_ATTACK) {
            player.getInventory().addAllIngredients(findings);
        }
    }

    public boolean isActive() {
        return active;
    }

    public TripEndReason getEndReason() {
        return endReason;
    }

    public Map<IngredientType, Integer> getFindings() {
        return findings;
    }

    public int getEnergy() {
        return player.getEnergy().getCurrent();
    }

    public Forest getForest() {
        return forest;
    }
}
