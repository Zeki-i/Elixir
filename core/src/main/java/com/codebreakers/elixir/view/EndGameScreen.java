package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.ElixirGame;

// Oyun sonu ekrani: resim, buyuk baslik, turuncu firca cizgisi, metin ve ana menu butonu.
public class EndGameScreen extends BaseScreen {
    private static final Color MOON = Color.valueOf("c8ccd8");

    public EndGameScreen(final ElixirGame game, boolean won) {
        super(game);

        Table root = new Table();
        root.setFillParent(true);
        root.setBackground(assets.solid(Assets.NAVY));
        stage.addActor(root);

        String title;
        String text;
        String textStyle;
        float brushWidth;
        Table art = new Table();
        if (won) {
            title = "The Stone is Yours";
            text = "Your wife is saved!\nCongratulations";
            textStyle = "antonLarge";
            brushWidth = 400f;
            // stone.png zaten bej halkali krem daire icinde kristal
            Image stone = new Image(assets.get("stone"));
            stone.setScaling(Scaling.fit);
            art.add(stone).size(176f);
        } else {
            title = "Game Over";
            text = "Thirty days have passed. Without the Philosopher's Stone, your wife could not be saved.";
            textStyle = "antonText";
            brushWidth = 320f;
            // Kum saati ve sag ustunde kucuk ay
            Image hourglass = new Image(assets.get("gameover"));
            hourglass.setScaling(Scaling.fit);
            art.add(hourglass).size(130f, 170f);
            art.add(new Image(assets.circle(MOON))).size(16f).top().padLeft(2f);
        }
        root.add(art).row();

        root.add(new Label(title, assets.getSkin(), "headline")).padTop(10f).row();
        root.add(new Image(assets.getBrushTexture())).size(brushWidth, 24f).padTop(-6f).row();

        Label body = new Label(text, assets.getSkin(), textStyle);
        body.setWrap(true);
        body.setAlignment(Align.center);
        root.add(body).width(660f).padTop(18f).row();

        TextButton menuButton = new TextButton("Return to main menu", assets.getSkin(), "menuPillYellow");
        menuButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                game.getMenuController().backToMainMenu();
            }
        });
        root.add(menuButton).width(290f).height(62f).padTop(24f);
    }
}
