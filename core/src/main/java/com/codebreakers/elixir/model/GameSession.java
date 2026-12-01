package com.codebreakers.elixir.model;

import java.util.Random;

public class GameSession {
    public static final int STONE_PRICE = 2000;

    private DayCycle dayCycle;
    private Player player;
    private Forest forest;
    private AlchemyShop shop;
    private ExplorationTrip currentTrip;
    private GameStatus status;
    private Random random;

    public GameSession() {
        random = new Random();
        createObjects();
    }

    private void createObjects() {
        dayCycle = new DayCycle();
        player = new Player();
        forest = new Forest();
        shop = new AlchemyShop(random);
        currentTrip = null;
        status = GameStatus.IN_PROGRESS;
    }

    public void startNewGame() {
        createObjects();
        startDay();
    }

    public void startDay() {
        player.getEnergy().refill();
        forest.resetForNewDay();
        shop.openForDay(dayCycle.getCurrentDay());
    }

    public void endDay() {
        if (status != GameStatus.IN_PROGRESS) {
            return;
        }
        if (currentTrip != null) {
            returnToShop();
        }
        shop.closeForDay();
        if (dayCycle.isFinalDay()) {
            status = GameStatus.LOST;
            return;
        }
        dayCycle.nextDay();
        startDay();
    }

    public boolean canGoToForest() {
        return status == GameStatus.IN_PROGRESS && !dayCycle.isTripTakenToday();
    }

    public ExplorationTrip startExploration() {
        if (!canGoToForest()) {
            return null;
        }
        dayCycle.markTripTaken();
        currentTrip = new ExplorationTrip(forest, player, random);
        return currentTrip;
    }

    public void returnToShop() {
        if (currentTrip == null) {
            return;
        }
        if (currentTrip.isActive()) {
            currentTrip.returnToShop();
        }
        currentTrip = null;
    }

    public boolean unlockNextLayer() {
        if (status != GameStatus.IN_PROGRESS) {
            return false;
        }
        ForestLayer next = forest.getNextLockedLayer();
        if (next == null) {
            return false;
        }
        if (!player.spendGold(next.getUnlockCost())) {
            return false;
        }
        forest.unlockNextLayer();
        return true;
    }

    public boolean brewPotion(PotionType potion) {
        if (status != GameStatus.IN_PROGRESS) {
            return false;
        }
        return shop.getCauldron().brew(potion, player.getInventory());
    }

    public boolean sellPotion(Customer customer) {
        if (status != GameStatus.IN_PROGRESS) {
            return false;
        }
        return shop.sellCustomer(customer, player);
    }

    public boolean buyPhilosophersStone() {
        if (status != GameStatus.IN_PROGRESS) {
            return false;
        }
        if (!forest.isFinalLayerUnlocked()) {
            return false;
        }
        if (!player.spendGold(STONE_PRICE)) {
            return false;
        }
        status = GameStatus.WON;
        return true;
    }

    public boolean isGameOver() {
        return status == GameStatus.WON || status == GameStatus.LOST;
    }

    public DayCycle getDayCycle() {
        return dayCycle;
    }

    public Player getPlayer() {
        return player;
    }

    public Forest getForest() {
        return forest;
    }

    public AlchemyShop getShop() {
        return shop;
    }

    public ExplorationTrip getCurrentTrip() {
        return currentTrip;
    }

    public GameStatus getStatus() {
        return status;
    }
}
