package com.codebreakers.elixir.model;

public class Forest {
    public static final int LAYER_COUNT = 5;

    private ForestLayer[] layers;
    private int currentLayerIndex;
    private int unlockedLayerCount;

    public Forest() {
        layers = new ForestLayer[LAYER_COUNT];
        createLayers();
        currentLayerIndex = 0;
        unlockedLayerCount = 1;
    }

    public void createLayers() {
        DropTable meadow = new DropTable();
        meadow.addChance(IngredientType.WILD_HERB, 60);

        DropTable hollows = new DropTable();
        hollows.addChance(IngredientType.WILD_HERB, 20);
        hollows.addChance(IngredientType.MAGIC_MUSHROOM, 40);

        DropTable caverns = new DropTable();
        caverns.addChance(IngredientType.WILD_HERB, 10);
        caverns.addChance(IngredientType.MAGIC_MUSHROOM, 10);
        caverns.addChance(IngredientType.BAT_WING, 40);

        DropTable grove = new DropTable();
        grove.addChance(IngredientType.WILD_HERB, 4);
        grove.addChance(IngredientType.MAGIC_MUSHROOM, 6);
        grove.addChance(IngredientType.BAT_WING, 10);
        grove.addChance(IngredientType.PHOENIX_FEATHER, 40);

        DropTable peak = new DropTable();
        peak.addChance(IngredientType.WILD_HERB, 2);
        peak.addChance(IngredientType.MAGIC_MUSHROOM, 2);
        peak.addChance(IngredientType.BAT_WING, 6);
        peak.addChance(IngredientType.PHOENIX_FEATHER, 10);
        peak.addChance(IngredientType.GOLDEN_FLOWER, 40);

        layers[0] = new ForestLayer(1, "Whispering Meadow", 0, meadow);
        layers[1] = new ForestLayer(2, "Fungal Hollows", 100, hollows);
        layers[2] = new ForestLayer(3, "Shadow Caverns", 250, caverns);
        layers[3] = new ForestLayer(4, "Celestial Grove", 500, grove);
        layers[4] = new ForestLayer(5, "Aether Peak & Tower", 800, peak);

        layers[0].unlock();
    }

    public ForestLayer getCurrentLayer() {
        return layers[currentLayerIndex];
    }

    public boolean switchToLayer(int index) {
        if (index < 0 || index >= LAYER_COUNT) {
            return false;
        }
        if (!layers[index].isUnlocked()) {
            return false;
        }
        currentLayerIndex = index;
        return true;
    }

    public ForestLayer getNextLockedLayer() {
        if (unlockedLayerCount >= LAYER_COUNT) {
            return null;
        }
        return layers[unlockedLayerCount];
    }

    public boolean unlockNextLayer() {
        if (unlockedLayerCount >= LAYER_COUNT) {
            return false;
        }
        layers[unlockedLayerCount].unlock();
        unlockedLayerCount++;
        return true;
    }

    public boolean isFinalLayerUnlocked() {
        return layers[LAYER_COUNT - 1].isUnlocked();
    }

    public void resetForNewDay() {
        for (int i = 0; i < LAYER_COUNT; i++) {
            layers[i].getGrid().resetAllTiles();
        }
    }

    public void restoreLayers(int unlockedCount, int[] rows, int[] cols) {
        if (unlockedCount < 1) {
            unlockedCount = 1;
        }
        if (unlockedCount > LAYER_COUNT) {
            unlockedCount = LAYER_COUNT;
        }
        unlockedLayerCount = unlockedCount;
        for (int i = 0; i < unlockedCount; i++) {
            layers[i].unlock();
        }
        for (int i = 0; i < LAYER_COUNT; i++) {
            if (rows != null && cols != null && i < rows.length && i < cols.length
                    && layers[i].getGrid().isInside(rows[i], cols[i])) {
                layers[i].moveCharacterTo(rows[i], cols[i]);
            }
        }
    }

    public ForestLayer getLayer(int index) {
        return layers[index];
    }

    public int getCurrentLayerIndex() {
        return currentLayerIndex;
    }

    public int getUnlockedLayerCount() {
        return unlockedLayerCount;
    }
}
