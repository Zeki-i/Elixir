package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.model.IngredientType;
import com.codebreakers.elixir.model.Inventory;

// Malzeme paneli: lacivert zemin, sirt cantasi ikonlu baslik.
// Her satir: daire icinde ikon, isim + bulundugu layer'lar, sagda adet.
// Sahip olunmayan malzemeler gri daire ve soluk yaziyla gosterilir.
public class IngredientsPanel extends Table {
    private static final Color CIRCLE_ON = Color.valueOf("efe0b8");
    private static final Color CIRCLE_OFF = Color.valueOf("6e6473");
    private static final float FADED = 0.45f;

    private Assets assets;
    private Inventory inventory;

    public IngredientsPanel(Assets assets, Inventory inventory) {
        this.assets = assets;
        this.inventory = inventory;
        setBackground(assets.solid(Assets.NAVY));
        pad(10f, 12f, 12f, 12f);
        top();
        refresh();
    }

    public void refresh() {
        clearChildren();

        Table header = new Table();
        Image bag = new Image(assets.get("backpack"));
        bag.setScaling(Scaling.fit);
        bag.setColor(Assets.CREAM);
        header.add(bag).size(30f).padRight(10f);
        header.add(new Label("Ingredients", assets.getSkin(), "cream"));
        add(header).colspan(3).padBottom(12f).row();

        for (IngredientType type : IngredientType.values()) {
            int count = inventory.getIngredientCount(type);
            boolean have = count > 0;

            Table iconBox = new Table();
            iconBox.setBackground(assets.circle(have ? CIRCLE_ON : CIRCLE_OFF));
            Image icon = new Image(assets.getIngredientIcon(type));
            icon.setScaling(Scaling.fit);
            iconBox.add(icon).size(26f);

            Table names = new Table();
            names.add(new Label(type.getDisplayName(), assets.getSkin(), "creamBold")).left().row();
            names.add(new Label(layerText(type), assets.getSkin(), "creamSmall")).left();

            Label countLabel = new Label("" + count, assets.getSkin(), "cream");

            if (!have) {
                icon.setColor(1f, 1f, 1f, FADED);
                names.setColor(1f, 1f, 1f, FADED);
                countLabel.setColor(1f, 1f, 1f, FADED);
            }

            add(iconBox).size(44f).padRight(10f).padBottom(10f);
            add(names).expandX().left().padBottom(10f);
            add(countLabel).right().padBottom(10f).row();
        }
    }

    // "All layers", "Layers 3-5" ya da "Layer 5 only"
    private static String layerText(IngredientType type) {
        int first = type.getFirstLayer();
        if (first == 1) {
            return "All layers";
        }
        if (first == 5) {
            return "Layer 5 only";
        }
        return "Layers " + first + "\u20135";
    }
}
