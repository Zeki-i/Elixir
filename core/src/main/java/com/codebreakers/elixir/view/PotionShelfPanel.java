package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.model.CustomerType;
import com.codebreakers.elixir.model.Inventory;
import com.codebreakers.elixir.model.PotionType;

// Iksir rafi: malzeme paneliyle ayni tarz. Baslik ortada, sise ikonu sagda.
// Her satir: daire icinde iksir ikonu, isim + "Wanted by ...", sagda adet. Stokta yoksa soluk.
public class PotionShelfPanel extends Table {
    private static final Color CIRCLE_ON = Color.valueOf("efe0b8");
    private static final Color CIRCLE_OFF = Color.valueOf("6e6473");
    private static final float FADED = 0.45f;

    private Assets assets;
    private Inventory inventory;

    public PotionShelfPanel(Assets assets, Inventory inventory) {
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
        header.add().width(30f);
        header.add(new Label("Potion Shelf", assets.getSkin(), "cream")).expandX();
        Image bottle = new Image(assets.get("bottle"));
        bottle.setScaling(Scaling.fit);
        bottle.setColor(Assets.CREAM);
        header.add(bottle).size(30f);
        add(header).colspan(3).growX().padBottom(12f).row();

        for (PotionType potion : PotionType.values()) {
            int count = inventory.getPotionCount(potion);
            boolean have = count > 0;

            Table iconBox = new Table();
            iconBox.setBackground(assets.circle(have ? CIRCLE_ON : CIRCLE_OFF));
            Image icon = new Image(assets.getPotionIcon(potion));
            icon.setScaling(Scaling.fit);
            iconBox.add(icon).size(26f);

            Table names = new Table();
            names.add(new Label(potion.getDisplayName(), assets.getSkin(), "creamBold")).left().row();
            names.add(new Label("Wanted by " + CustomerType.buyerOf(potion).getDisplayName(),
                    assets.getSkin(), "creamSmall")).left();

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
}
