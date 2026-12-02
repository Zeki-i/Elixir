package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.ElixirGame;

import java.util.Locale;

public class BuyStoneDialog extends GameDialog {
    private static final int STONE_PRICE = 2000;
    private static final Color BACKGROUND = Color.valueOf("f8e8c8");
    private static final Color PRICE_BOX = Color.valueOf("cdbf98");
    private static final Color ICON = Color.valueOf("4a3d30");

    private ElixirGame game;

    public BuyStoneDialog(ElixirGame game) {
        super("", game.getAssets());
        this.game = game;

        setBackground(assets.panel(BACKGROUND));
        getTitleTable().clear();
        pad(22f, 24f, 22f, 24f);

        Table content = getContentTable();
        content.defaults().pad(0f);

        Table art = new Table();
        Image tower = new Image(assets.get("tower"));
        tower.setScaling(Scaling.fit);
        art.add(tower).size(90f, 170f).padRight(50f);
        Image stone = new Image(assets.get("stone"));
        stone.setScaling(Scaling.fit);
        art.add(stone).size(110f, 170f);
        content.add(art).padBottom(14f).row();

        Table box = new Table();
        box.setBackground(assets.panel(PRICE_BOX));

        Table header = new Table();
        header.pad(12f, 18f, 12f, 18f);
        header.add(new Label("Philosopher's Stone", assets.getSkin(), "brownSerif")).left().expandX();
        Image coin = new Image(assets.get("coin"));
        coin.setScaling(Scaling.fit);
        header.add(coin).size(36f).padRight(10f);
        header.add(new Label(formatGold(STONE_PRICE), assets.getSkin(), "brownNumber"));
        box.add(header).growX().row();

        box.add(new Image(assets.solid(BACKGROUND))).growX().height(2f).row();

        Table goldRow = new Table();
        goldRow.top();
        goldRow.pad(10f, 18f, 10f, 18f);
        int gold = game.getSession().getPlayer().getGold();
        goldRow.add(new Label("Your gold", assets.getSkin(), "brownMuted")).left().expandX();
        goldRow.add(new Label(formatGold(gold), assets.getSkin(), "brownMuted")).right();
        box.add(goldRow).growX().height(90f);

        content.add(box).width(500f).row();

        Table info = new Table();
        Image infoIcon = new Image(assets.get("info"));
        infoIcon.setScaling(Scaling.fit);
        infoIcon.setColor(ICON);
        info.add(infoIcon).size(20f).padRight(10f);
        Label infoLabel = new Label("Buying the stone ends the game and saves your wife.", assets.getSkin(), "brownText");
        infoLabel.setWrap(true);
        info.add(infoLabel).width(460f);
        content.add(info).left().padTop(14f).padLeft(4f).row();

        getButtonTable().defaults().width(240f).height(50f).pad(14f, 8f, 0f, 8f);
        TextButton notYet = new TextButton("Not yet", assets.getSkin(), "stoneNo");
        button(notYet, "no");

        TextButton buy = new TextButton("Buy the stone", assets.getSkin(), "stoneBuy");
        Image gem = new Image(assets.get("gem"));
        gem.setScaling(Scaling.fit);
        gem.setColor(Color.valueOf("1e1610"));
        buy.clearChildren();
        buy.add(gem).size(18f).padRight(10f);
        buy.add(buy.getLabel());
        button(buy, "buy");
    }

    private static String formatGold(int amount) {
        return String.format(Locale.US, "%,d", amount);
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
