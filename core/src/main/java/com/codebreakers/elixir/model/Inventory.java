package com.codebreakers.elixir.model;

import java.util.EnumMap;
import java.util.Map;

public class Inventory {
    private EnumMap<IngredientType, Integer> ingredients;
    private EnumMap<PotionType, Integer> potions;

    public Inventory() {
        ingredients = new EnumMap<>(IngredientType.class);
        potions = new EnumMap<>(PotionType.class);
        for (IngredientType type : IngredientType.values()) {
            ingredients.put(type, 0);
        }
        for (PotionType type : PotionType.values()) {
            potions.put(type, 0);
        }
    }

    public void addIngredient(IngredientType type, int amount) {
        ingredients.put(type, ingredients.get(type) + amount);
    }

    public void addAllIngredients(Map<IngredientType, Integer> found) {
        for (IngredientType type : found.keySet()) {
            addIngredient(type, found.get(type));
        }
    }

    public boolean hasIngredients(Map<IngredientType, Integer> required) {
        for (IngredientType type : required.keySet()) {
            if (ingredients.get(type) < required.get(type)) {
                return false;
            }
        }
        return true;
    }

    public boolean removeIngredients(Map<IngredientType, Integer> required) {
        if (!hasIngredients(required)) {
            return false;
        }
        for (IngredientType type : required.keySet()) {
            ingredients.put(type, ingredients.get(type) - required.get(type));
        }
        return true;
    }

    public void addPotion(PotionType type) {
        addPotions(type, 1);
    }

    public void addPotions(PotionType type, int amount) {
        potions.put(type, potions.get(type) + amount);
    }

    public boolean removePotion(PotionType type) {
        if (!hasPotion(type)) {
            return false;
        }
        potions.put(type, potions.get(type) - 1);
        return true;
    }

    public boolean hasPotion(PotionType type) {
        return potions.get(type) > 0;
    }

    public int getIngredientCount(IngredientType type) {
        return ingredients.get(type);
    }

    public int getPotionCount(PotionType type) {
        return potions.get(type);
    }
}
