package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.model.Cauldron;
import com.codebreakers.elixir.model.CustomerType;
import com.codebreakers.elixir.model.IngredientType;
import com.codebreakers.elixir.model.Inventory;
import com.codebreakers.elixir.model.PotionType;
import com.codebreakers.elixir.model.Recipe;

// Kazan paneli: her iksir icin bir satir, satirlar arasinda ince cizgi.
//   (ikon) Isim / "Dwarf . 30 gold"   [malzeme x1] [malzeme x2] ...   [Brew]
// Yetmeyen malzemenin chip'i kirmizi; tarif tamam degilse Brew kapali (gri).
public class CauldronPanel extends Table {
    private static final Color CIRCLE = Color.valueOf("efe0b8");
    private static final Color CHIP = Color.valueOf("4a4270");
    private static final Color CHIP_RED = Color.valueOf("c8453c");
    private static final Color DIVIDER = Color.valueOf("3a3160");

    private Assets assets;
    private Cauldron cauldron;
    private Inventory inventory;
    private AlchemyShopScreen screen;

    public CauldronPanel(Assets assets, Cauldron cauldron, Inventory inventory, AlchemyShopScreen screen) {
        this.assets = assets;
        this.cauldron = cauldron;
        this.inventory = inventory;
        this.screen = screen;
        setBackground(assets.solid(Assets.NAVY));
        pad(10f, 20f, 14f, 20f);
        top();
        refresh();
    }

    public void refresh() {
        clearChildren();

        // Baslik ortada, kazan ikonu sagda (soldaki bos hucre basligi ortalar)
        Table header = new Table();
        header.add().width(40f);
        header.add(new Label("Cauldron", assets.getSkin(), "cream")).expandX();
        Image pot = new Image(assets.get("cauldron"));
        pot.setScaling(Scaling.fit);
        header.add(pot).size(40f);
        add(header).growX().padBottom(8f).row();

        for (final PotionType potion : PotionType.values()) {
            Recipe recipe = cauldron.getRecipe(potion);
            CustomerType buyer = CustomerType.buyerOf(potion);

            add(new Image(assets.solid(DIVIDER))).growX().height(2f).row();

            Table row = new Table();

            Table iconBox = new Table();
            iconBox.setBackground(assets.circle(CIRCLE));
            Image icon = new Image(assets.getPotionIcon(potion));
            icon.setScaling(Scaling.fit);
            iconBox.add(icon).size(26f);
            row.add(iconBox).size(42f).padRight(10f);

            Table names = new Table();
            names.add(new Label(potion.getDisplayName(), assets.getSkin(), "creamBold")).left().row();
            names.add(new Label(buyer.getDisplayName() + " \u00b7 " + buyer.getPayment() + " gold",
                    assets.getSkin(), "creamSmall")).left();
            row.add(names).width(140f).left();

            // Her malzeme icin bir chip; yetmiyorsa kirmizi
            Table chips = new Table();
            for (IngredientType type : recipe.getRequirements().keySet()) {
                int need = recipe.getRequirements().get(type);
                boolean enough = inventory.getIngredientCount(type) >= need;

                Table chip = new Table();
                chip.setBackground(assets.chip(enough ? CHIP : CHIP_RED));
                Table chipIcon = new Table();
                chipIcon.setBackground(assets.circle(CIRCLE));
                Image ingredientIcon = new Image(assets.getIngredientIcon(type));
                ingredientIcon.setScaling(Scaling.fit);
                chipIcon.add(ingredientIcon).size(15f);
                chip.add(chipIcon).size(22f).padRight(3f);
                chip.add(new Label("\u00d7" + need, assets.getSkin(), enough ? "creamSmall" : "redSmall"));
                chips.add(chip).height(28f).padRight(4f);
            }
            row.add(chips).expandX().left();

            TextButton brewButton = new TextButton("Brew", assets.getSkin(), "outlineGold");
            boolean canBrew = recipe.canBrewWith(inventory);
            Image flask = new Image(assets.get("flask"));
            flask.setScaling(Scaling.fit);
            flask.setColor(canBrew ? Assets.CREAM : Color.valueOf("6f6a85"));
            brewButton.clearChildren();
            brewButton.add(flask).size(16f).padRight(6f);
            brewButton.add(brewButton.getLabel());
            brewButton.setDisabled(!canBrew);
            brewButton.addListener(new ChangeListener() {
                @Override
                public void changed(ChangeEvent event, Actor actor) {
                    screen.brew(potion);
                }
            });
            row.add(brewButton).width(90f).height(38f);

            add(row).growX().padTop(9f).padBottom(9f).row();
        }
    }
}
