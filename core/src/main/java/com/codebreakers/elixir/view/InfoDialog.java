package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.Align;

// Bilgi penceresi (Not Enough Gold, Saved, Locked...): Unlock Layer penceresiyle ayni krem stil.
public class InfoDialog extends GameDialog {
    private static final Color BACKGROUND = Color.valueOf("f9e6c6");

    public InfoDialog(String title, String message, Assets assets) {
        super("", assets);

        setBackground(assets.panel(BACKGROUND));
        getTitleTable().clear();
        pad(30f, 60f, 36f, 60f);

        getContentTable().add(new Label(title.toUpperCase(), assets.getSkin(), "pauseTitle")).row();
        Label text = new Label(message, assets.getSkin(), "readingDark");
        text.setWrap(true);
        text.setAlignment(Align.center);
        getContentTable().add(text).width(440f).padTop(10f).padBottom(22f);

        getButtonTable().defaults().width(240f).height(68f).pad(0f).minWidth(0f);
        button(new TextButton("OK", assets.getSkin(), "pausePill"), "ok");
    }
}
