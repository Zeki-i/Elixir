package com.codebreakers.elixir.model;

public class Player {
    private int gold;
    private Inventory inventory;
    private Energy energy;

    public Player() {
        gold = 0;
        inventory = new Inventory();
        energy = new Energy();
    }

    public void earnGold(int amount) {
        if (amount > 0) {
            gold += amount;
        }
    }

    public boolean spendGold(int amount) {
        if (!canAfford(amount)) {
            return false;
        }
        gold -= amount;
        return true;
    }

    public boolean canAfford(int amount) {
        return gold >= amount;
    }

    public int getGold() {
        return gold;
    }

    public void setGold(int gold) {
        if (gold < 0) {
            gold = 0;
        }
        this.gold = gold;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Energy getEnergy() {
        return energy;
    }
}
