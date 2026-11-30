package com.codebreakers.elixir.model;

public enum IngredientType {
    WILD_HERB("Wild Herb", 1),
    MAGIC_MUSHROOM("Magic Mushroom", 2),
    BAT_WING("Bat Wing", 3),
    PHOENIX_FEATHER("Phoenix Feather", 4),
    GOLDEN_FLOWER("Golden Flower", 5);

    private final String displayName;
    private final int firstLayer;

    IngredientType(String displayName, int firstLayer) {
        this.displayName = displayName;
        this.firstLayer = firstLayer;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getFirstLayer() {
        return firstLayer;
    }

    // text for the ingredients panel, e.g. "Layers 2-5"
    public String getLayerText() {
        if (firstLayer == 5) {
            return "Layer 5";
        }
        return "Layers " + firstLayer + "-5";
    }
}
