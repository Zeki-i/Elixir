package com.codebreakers.elixir.model;

import java.util.EnumMap;

public class Cauldron {
    private EnumMap<PotionType, Recipe> recipes;

    public Cauldron() {
        recipes = new EnumMap<>(PotionType.class);
        createRecipes();
    }

    public void createRecipes() {
        Recipe growth = new Recipe(PotionType.GROWTH);
        growth.addRequirement(IngredientType.WILD_HERB, 1);
        recipes.put(PotionType.GROWTH, growth);

        Recipe dream = new Recipe(PotionType.DREAM);
        dream.addRequirement(IngredientType.WILD_HERB, 2);
        dream.addRequirement(IngredientType.MAGIC_MUSHROOM, 1);
        recipes.put(PotionType.DREAM, dream);

        Recipe fire = new Recipe(PotionType.FIRE);
        fire.addRequirement(IngredientType.WILD_HERB, 3);
        fire.addRequirement(IngredientType.MAGIC_MUSHROOM, 2);
        fire.addRequirement(IngredientType.BAT_WING, 1);
        recipes.put(PotionType.FIRE, fire);

        Recipe love = new Recipe(PotionType.LOVE);
        love.addRequirement(IngredientType.WILD_HERB, 4);
        love.addRequirement(IngredientType.MAGIC_MUSHROOM, 3);
        love.addRequirement(IngredientType.BAT_WING, 2);
        love.addRequirement(IngredientType.PHOENIX_FEATHER, 1);
        recipes.put(PotionType.LOVE, love);

        Recipe beauty = new Recipe(PotionType.BEAUTY);
        beauty.addRequirement(IngredientType.WILD_HERB, 5);
        beauty.addRequirement(IngredientType.MAGIC_MUSHROOM, 4);
        beauty.addRequirement(IngredientType.BAT_WING, 3);
        beauty.addRequirement(IngredientType.PHOENIX_FEATHER, 2);
        beauty.addRequirement(IngredientType.GOLDEN_FLOWER, 1);
        recipes.put(PotionType.BEAUTY, beauty);
    }

    public boolean canBrew(PotionType potionType, Inventory inventory) {
        return getRecipe(potionType).canBrewWith(inventory);
    }

    public boolean brew(PotionType potionType, Inventory inventory) {
        if (!canBrew(potionType, inventory)) {
            return false;
        }
        inventory.removeIngredients(getRecipe(potionType).getRequirements());
        inventory.addPotion(potionType);
        return true;
    }

    public Recipe getRecipe(PotionType potionType) {
        return recipes.get(potionType);
    }
}
