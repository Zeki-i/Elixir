package com.codebreakers.elixir.model;

public enum PotionType {
    GROWTH("Growth Potion"),
    DREAM("Dream Potion"),
    FIRE("Fire Potion"),
    LOVE("Love Potion"),
    BEAUTY("Beauty Potion");

    private final String displayName;

    PotionType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
