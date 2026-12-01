package com.codebreakers.elixir.model;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Random;

public class DropTable {
    public static final int ATTACK_CHANCE = 8;
    public static final int EMPTY_CHANCE = 32;

    private EnumMap<IngredientType, Integer> ingredientChances;

    public DropTable() {
        ingredientChances = new EnumMap<>(IngredientType.class);
    }

    public void addChance(IngredientType ingredient, int chance) {
        ingredientChances.put(ingredient, chance);
    }

    public TileOutcome rollOutcome(Random random) {
        int roll = random.nextInt(100);
        if (roll < ATTACK_CHANCE) {
            return new AnimalAttack();
        }
        if (roll < ATTACK_CHANCE + EMPTY_CHANCE) {
            return new EmptyTile();
        }
        IngredientType found = pickIngredient(roll - ATTACK_CHANCE - EMPTY_CHANCE);
        return new IngredientFound(found, 1);
    }

    public List<IngredientType> getPossibleIngredients() {
        List<IngredientType> list = new ArrayList<>();
        for (IngredientType type : ingredientChances.keySet()) {
            list.add(type);
        }
        return list;
    }

    private IngredientType pickIngredient(int roll) {
        int total = 0;
        for (IngredientType type : ingredientChances.keySet()) {
            total += ingredientChances.get(type);
            if (roll < total) {
                return type;
            }
        }
        return IngredientType.WILD_HERB;
    }
}
