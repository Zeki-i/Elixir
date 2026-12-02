package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.codebreakers.elixir.ElixirGame;
import com.codebreakers.elixir.model.ForestLayer;

// Layer kilidi acma penceresi: pause menusuyle ayni krem zemin ve sari hap butonlar.
public class UnlockLayerDialog extends GameDialog {
    private static final Color BACKGROUND = Color.valueOf("f9e6c6");

    private ElixirGame game;
    private ForestScreen screen;

    public UnlockLayerDialog(ElixirGame game, ForestLayer layer, ForestScreen screen) {
        super("", game.getAssets());
        this.game = game;
        this.screen = screen;

        setBackground(assets.panel(BACKGROUND));
        getTitleTable().clear();
        pad(30f, 70f, 40f, 70f);

        getContentTable().add(new Label("UNLOCK LAYER", assets.getSkin(), "pauseTitle")).row();
        getContentTable().add(new Label("Layer " + layer.getNumber() + " for " + layer.getUnlockCost() + " gold",
                assets.getSkin(), "pauseSub")).padTop(6f).padBottom(18f);

        getButtonTable().defaults().width(300f).height(72f).pad(0f).minWidth(0f);
        button(new TextButton("Unlock", assets.getSkin(), "pausePill"), "unlock");
        getButtonTable().row();
        getButtonTable().add().height(24f).row();
        button(new TextButton("Cancel", assets.getSkin(), "pausePill"), "cancel");
    }

    @Override
    protected void result(Object object) {
        if (!"unlock".equals(object)) {
            return;
        }
        Stage stage = getStage();
        if (game.getForestController().unlockNextLayer()) {
            screen.refresh();
            screen.showMessage("Layer unlocked! You start at the top-left tile.");
        } else {
            new InfoDialog("Not Enough Gold", "You don't have enough gold to unlock this layer.", assets).show(stage);
        }
    }
}
