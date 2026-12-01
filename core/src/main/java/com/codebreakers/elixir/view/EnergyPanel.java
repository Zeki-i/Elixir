package com.codebreakers.elixir.view;

import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Scaling;

// Sagdaki "ENERGY" paneli: buyuk mavi sayi, "/ 8" ve 8 kristal.
public class EnergyPanel extends Table {
    private static final int MAX_ENERGY = 8;

    private Assets assets;
    private Label numberLabel;
    private Table crystals;

    public EnergyPanel(Assets assets) {
        this.assets = assets;
        setBackground(assets.goldFrame());
        pad(14f, 16f, 14f, 16f);

        add(new Label("ENERGY", assets.getSkin(), "goldSerif")).left().row();

        Table numberRow = new Table();
        numberLabel = new Label("", assets.getSkin(), "blueBig");
        numberRow.add(numberLabel).bottom();
        numberRow.add(new Label("/ " + MAX_ENERGY, assets.getSkin(), "creamBold")).bottom().padLeft(8f).padBottom(8f);
        add(numberRow).left().padTop(2f).row();

        crystals = new Table();
        add(crystals).left().padTop(6f).row();

        add(new Label("1 per search \u00b7 refills each morning", assets.getSkin(), "creamDim")).left().padTop(8f);
    }

    public void refresh(int energy) {
        numberLabel.setText(String.valueOf(energy));
        crystals.clearChildren();
        for (int i = 0; i < MAX_ENERGY; i++) {
            Image crystal = new Image(assets.get(i < energy ? "crystal_full" : "crystal_empty"));
            crystal.setScaling(Scaling.fit);
            crystals.add(crystal).size(26f, 34f).padRight(9f);
        }
    }
}
