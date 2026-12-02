package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.Align;

// Tutorial penceresi: krem zemin, solda serif "TUTORIAL" basligi, ortali metin, Return butonu.
public class TutorialDialog extends GameDialog {
    private static final Color BACKGROUND = Color.valueOf("f9e6c6");
    private static final String TEXT =
            "To begin playing, the player must either create a new game or load an existing one, "
            + "which will take them to the game's main screen. This screen features sections for "
            + "customers, ingredients, and potion recipes. Each day, the player must venture into "
            + "the forest to search for new ingredients, use them to craft potions, and fulfill "
            + "customer orders. By earning money through these completed orders, the player can "
            + "unlock various levels within the forest and progress in the story; they must reach "
            + "the fifth level and obtain the Philosopher's Stone to successfully complete the game.";

    // Return'e basilinca calisir (pause menusunden acildiysa menuyu geri acar). null olabilir.
    private Runnable onReturn;

    public TutorialDialog(Assets assets, Runnable onReturn) {
        super("", assets);
        this.onReturn = onReturn;

        setBackground(assets.panel(BACKGROUND));
        getTitleTable().clear();
        pad(20f, 24f, 24f, 24f);

        getContentTable().add(new Label("TUTORIAL", assets.getSkin(), "pauseTitle")).left().padLeft(10f).row();

        Label body = new Label(TEXT, assets.getSkin(), "readingDark");
        body.setWrap(true);
        body.setAlignment(Align.center);
        getContentTable().add(body).width(820f).padTop(22f).padBottom(14f);

        getButtonTable().defaults().width(240f).height(64f).pad(0f).minWidth(0f);
        button(new TextButton("Return", assets.getSkin(), "pausePill"), "return");
    }

    @Override
    protected void result(Object object) {
        if (onReturn != null) {
            onReturn.run();
        }
    }
}
