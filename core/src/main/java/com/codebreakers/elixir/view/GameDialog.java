package com.codebreakers.elixir.view;

import com.badlogic.gdx.scenes.scene2d.ui.Dialog;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.Align;

// Butun dialoglarin ortak taban sinifi: ortak stil ve mesaj ekleme.
public class GameDialog extends Dialog {
    protected Assets assets;

    public GameDialog(String title, Assets assets) {
        super(title, assets.getSkin());
        this.assets = assets;

        getTitleLabel().setAlignment(Align.center);
        getTitleTable().padTop(14f);
        pad(60f, 28f, 22f, 28f);
        setMovable(false);
        setModal(true);

        getContentTable().defaults().pad(4f);
        getButtonTable().defaults().pad(8f, 6f, 0f, 6f).minWidth(130f).height(42f);
    }

    protected Label addMessage(String text, float width, String style) {
        Label label = new Label(text, assets.getSkin(), style);
        label.setWrap(true);
        label.setAlignment(Align.center);
        getContentTable().add(label).width(width).row();
        return label;
    }
}
