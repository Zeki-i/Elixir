package com.codebreakers.elixir.model;

import java.util.EnumMap;
import java.util.Map;

public class Recipe {
    private PotionType potion;
    private EnumMap<IngredientType, Integer> requirements;

    public Recipe(PotionType potion) {
        this.potion = potion;
        requirements = new EnumMap<>(IngredientType.class);
    }

    public void addRequirement(IngredientType ingredient, int amount) {
        requirements.put(ingredient, amount);
    }

    public boolean canBrewWith(Inventory inventory) {
        return inventory.hasIngredients(requirements);
    }

    public Map<IngredientType, Integer> getMissing(Inventory inventory) {
        EnumMap<IngredientType, Integer> missing = new EnumMap<>(IngredientType.class);
        for (IngredientType type : requirements.keySet()) {
            int have = inventory.getIngredientCount(type);
            int need = requirements.get(type);
            if (have < need) {
                missing.put(type, need - have);
            }
        }
        return missing;
    }

    public PotionType getPotion() {
        return potion;
    }

    public EnumMap<IngredientType, Integer> getRequirements() {
        return requirements;
    }
}

