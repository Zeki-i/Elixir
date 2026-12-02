package com.codebreakers.elixir.view;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.ElixirGame;

public class BuyStoneDialog extends GameDialog {
    private ElixirGame game;

    public BuyStoneDialog(ElixirGame game) {
        super("Aether Tower", game.getAssets());
        this.game = game;

        Image stone = new Image(assets.get("stone"));
        stone.setScaling(Scaling.fit);
        getContentTable().add(stone).size(110f).row();

        addMessage("The keeper of the tower offers you the Philosopher's Stone for 2000 gold.", 380f, "default");
        addMessage("You have " + game.getSession().getPlayer().getGold() + " gold.", 380f, "gold");

        button("Buy", "buy", assets.getSkin().get("gold", TextButton.TextButtonStyle.class));
        button("Not Yet", "no");
    }

    @Override
    protected void result(Object object) {
        if (!"buy".equals(object)) {
            return;
        }
        Stage stage = getStage();
        if (!game.getForestController().buyStone()) {
            new InfoDialog("Not Enough Gold", "You need 2000 gold to buy the Philosopher's Stone.", assets).show(stage);
        }
    }
}
