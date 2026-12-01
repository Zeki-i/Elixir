package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.model.IngredientType;

import java.util.Map;

// Sagdaki "TODAY'S FINDINGS" paneli: bu turda bulunan malzemeler ve uyari.
public class FindingsPanel extends Table {
    private static final Color ICON_CIRCLE = Color.valueOf("efe0b8");

    private Assets assets;
    private Table list;

    public FindingsPanel(Assets assets) {
        this.assets = assets;
        setBackground(assets.goldFrame());
        pad(14f, 16f, 14f, 16f);
        top();

        add(new Label("TODAY'S FINDINGS", assets.getSkin(), "goldSerif")).left().row();

        list = new Table();
        list.top().left();
        add(list).growX().height(200f).padTop(10f).row();

        // Hayvan saldirisi uyarisi
        Table warning = new Table();
        warning.setBackground(assets.warnBox());
        Image paw = new Image(assets.get("paw"));
        paw.setScaling(Scaling.fit);
        warning.add(paw).size(24f).padRight(10f);
        Label warningLabel = new Label("An animal attack takes all of today's findings.",
                assets.getSkin(), "creamSmall");
        warningLabel.setWrap(true);
        warning.add(warningLabel).width(220f).left();
        add(warning).growX().padTop(8f).row();

        Label note = new Label("Findings go to your inventory when you return.", assets.getSkin(), "creamDim");
        note.setWrap(true);
        add(note).width(290f).left().padTop(10f);
    }

    public void refresh(Map<IngredientType, Integer> findings) {
        list.clearChildren();
        if (findings.isEmpty()) {
            list.add(new Label("Nothing yet.", assets.getSkin(), "creamDim")).left();
            return;
        }
        for (IngredientType type : IngredientType.values()) {
            if (!findings.containsKey(type)) {
                continue;
            }
            Table iconCircle = new Table();
            iconCircle.setBackground(assets.circle(ICON_CIRCLE));
            Image icon = new Image(assets.getIngredientIcon(type));
            icon.setScaling(Scaling.fit);
            iconCircle.add(icon).size(24f);
            list.add(iconCircle).size(34f).padRight(10f).padBottom(6f);
            list.add(new Label(type.getDisplayName(), assets.getSkin(), "creamBold")).left().expandX().padBottom(6f);
            list.add(new Label("\u00d7" + findings.get(type), assets.getSkin(), "creamBold")).right().padBottom(6f);
            list.row();
        }
    }
}
