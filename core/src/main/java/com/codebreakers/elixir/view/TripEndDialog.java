package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.ElixirGame;
import com.codebreakers.elixir.model.IngredientType;
import com.codebreakers.elixir.model.TripEndReason;

import java.util.Map;

// Tur sonu penceresi: ustte sari cerceveli baslik karti, altta krem kart
// (aciklama, kaybedilen ya da envantere eklenen malzemeler, Return butonu).
public class TripEndDialog extends GameDialog {
    private static final float WIDTH = 600f;

    private ElixirGame game;

    // lostFindings: aramadan onceki bulgular (saldirida kaybedilenler)
    // currentFindings: turun su anki bulgulari (enerji bitince envantere eklenenler)
    public TripEndDialog(ElixirGame game, TripEndReason reason,
                         Map<IngredientType, Integer> lostFindings,
                         Map<IngredientType, Integer> currentFindings) {
        super("", game.getAssets());
        this.game = game;

        boolean attack = reason == TripEndReason.ANIMAL_ATTACK;

        // Pencerenin kendi zemini yok; iki kart ust uste duruyor.
        setBackground((Drawable) null);
        getTitleTable().clear();
        pad(0f);
        Table content = getContentTable();
        content.defaults().pad(0f);

        // Baslik karti
        Table header = new Table();
        header.setBackground(assets.yellowFrame(attack ? "orange" : "navy"));
        header.add(new Label(attack ? "ANIMAL ATTACK!" : "OUT OF ENERGY!", assets.getSkin(), "tripTitle"));
        content.add(header).width(WIDTH).height(110f).row();

        // Govde karti
        Table body = new Table();
        body.setBackground(assets.yellowFrame("cream"));
        body.pad(18f, 24f, 18f, 20f);

        String text = attack
                ? "A wild beast jumped out of the bushes. You dropped everything you found today and ran."
                : "You are too tired to search any further today. Your energy refills tomorrow morning.";
        Label message = new Label(text, assets.getSkin(), "antonDark");
        message.setWrap(true);
        message.setAlignment(Align.center);
        body.add(message).width(WIDTH - 60f).colspan(2).row();

        Label section = new Label(attack ? "LOST" : "ADDED TO YOUR INVENTORY", assets.getSkin(),
                attack ? "lostLabel" : "addedLabel");
        body.add(section).left().colspan(2).padTop(14f).row();

        // Alt satir: solda malzemeler, sagda Return butonu
        body.add(createItems(attack ? lostFindings : currentFindings)).left().bottom().expandX().padTop(6f);
        body.add(createReturnButton()).width(250f).height(62f).bottom().right();

        content.add(body).width(WIDTH).padTop(8f);
    }

    private Table createItems(Map<IngredientType, Integer> findings) {
        Table items = new Table();
        items.left();
        if (findings.isEmpty()) {
            items.add(new Label("Nothing", assets.getSkin(), "countDark")).left();
            return items;
        }
        int count = 0;
        for (IngredientType type : IngredientType.values()) {
            Integer amount = findings.get(type);
            if (amount == null || amount <= 0) {
                continue;
            }
            // Return butonuna yer kalsin diye 4 malzemeden sonra alt satira gec
            if (count > 0 && count % 4 == 0) {
                items.row();
            }
            count++;
            Table item = new Table();
            Table circle = new Table();
            circle.setBackground(new TextureRegionDrawable(new TextureRegion(assets.getItemCircle())));
            Image icon = new Image(assets.getIngredientIcon(type));
            icon.setScaling(Scaling.fit);
            circle.add(icon).size(36f);
            item.add(circle).size(56f).row();
            item.add(new Label("X" + amount, assets.getSkin(), "countDark")).right().padTop(-14f).padRight(-6f);
            items.add(item).padRight(12f).padTop(4f).bottom();
        }
        return items;
    }

    private TextButton createReturnButton() {
        TextButton button = new TextButton("Return to shop", assets.getSkin(), "menuPillYellow");
        Image arrow = new Image(assets.get("return"));
        arrow.setScaling(Scaling.fit);
        arrow.setColor(Color.BLACK);
        button.clearChildren();
        button.add(arrow).size(20f).padRight(10f);
        button.add(button.getLabel());
        button.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                game.getForestController().returnToShop();
            }
        });
        return button;
    }
}
