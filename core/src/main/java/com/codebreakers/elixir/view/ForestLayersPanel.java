package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.model.Forest;
import com.codebreakers.elixir.model.ForestLayer;
import com.codebreakers.elixir.model.IngredientType;

// Soldaki "Forest Layers" paneli. Her layer bir kart; tiklayinca o layer'a gecilir.
public class ForestLayersPanel extends Table {
    private static final Color CARD = Color.valueOf("211a33");
    private static final Color ACCENT_OPEN = Color.valueOf("5a9a4a");
    private static final Color ACCENT_CURRENT = Color.valueOf("7a68b8");
    private static final Color ACCENT_LOCKED = Color.valueOf("4a4560");
    private static final Color ICON_CIRCLE = Color.valueOf("efe0b8");

    private Assets assets;
    private Forest forest;
    private ForestScreen screen;

    public ForestLayersPanel(Assets assets, Forest forest, ForestScreen screen) {
        this.assets = assets;
        this.forest = forest;
        this.screen = screen;
        setBackground(assets.goldFrame());
        pad(16f, 14f, 16f, 14f);
        top();
        refresh();
    }

    public void refresh() {
        clearChildren();
        Label title = new Label("Forest Layers", assets.getSkin(), "cream");
        add(title).left().padLeft(4f).padBottom(12f).row();
        for (int i = 0; i < Forest.LAYER_COUNT; i++) {
            add(createEntry(i)).width(250f).height(92f).padBottom(10f).row();
        }
    }

    private Table createEntry(final int index) {
        ForestLayer layer = forest.getLayer(index);
        boolean current = index == forest.getCurrentLayerIndex();
        boolean unlocked = layer.isUnlocked();

        Color accent = ACCENT_LOCKED;
        if (current) {
            accent = ACCENT_CURRENT;
        } else if (unlocked) {
            accent = ACCENT_OPEN;
        }

        Table entry = new Table();
        entry.setBackground(current ? assets.goldCard() : assets.panel(CARD));
        entry.left();

        // Soldaki renkli serit
        entry.add(new Image(assets.solid(accent))).width(6f).growY().padLeft(4f).padTop(10f).padBottom(10f);

        Table content = new Table();
        content.left();

        // Ust satir: numara dairesi + layer adi
        Table header = new Table();
        Label number = new Label(String.valueOf(layer.getNumber()), assets.getSkin(), "creamBold");
        number.setAlignment(Align.center);
        Table numberCircle = new Table();
        numberCircle.setBackground(assets.circle(accent));
        numberCircle.add(number);
        header.add(numberCircle).size(26f).padRight(8f);
        Label name = new Label(layer.getName(), assets.getSkin(), "creamBold");
        name.setEllipsis(true);
        header.add(name).width(170f).left();
        content.add(header).left().row();

        // Alt satir: acik layer'da malzeme ikonlari, kilitlide kilit + ucret
        Table bottom = new Table();
        bottom.left();
        if (unlocked) {
            for (IngredientType type : layer.getDropTable().getPossibleIngredients()) {
                Table iconCircle = new Table();
                iconCircle.setBackground(assets.circle(ICON_CIRCLE));
                Image icon = new Image(assets.getIngredientIcon(type));
                icon.setScaling(Scaling.fit);
                iconCircle.add(icon).size(24f);
                bottom.add(iconCircle).size(32f).padRight(5f);
            }
        } else {
            Image lock = new Image(assets.get("lock"));
            lock.setScaling(Scaling.fit);
            bottom.add(lock).size(22f).padRight(6f);
            bottom.add(new Label("Locked \u00b7 " + layer.getUnlockCost() + " gold", assets.getSkin(), "creamSmall"));
        }
        content.add(bottom).left().padTop(8f).padLeft(34f);

        entry.add(content).expandX().fillX().left().padLeft(10f);

        if (!unlocked) {
            entry.getColor().a = 0.55f;
        }

        entry.setTouchable(Touchable.enabled);
        entry.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                screen.onLayerClicked(index);
            }
        });
        return entry;
    }
}
