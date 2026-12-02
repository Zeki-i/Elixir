package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.codebreakers.elixir.ElixirGame;

// Pause menusu: krem zemin, serif "PAUSED" basligi, sari hap butonlar.
public class PauseMenuDialog extends GameDialog {
    private static final Color BACKGROUND = Color.valueOf("f9e6c6");

    private ElixirGame game;
    private Stage stage;

    public PauseMenuDialog(ElixirGame game, Stage stage) {
        super("", game.getAssets());
        this.game = game;
        this.stage = stage;

        // Koyu pencere stili yerine krem zemin; baslik icerikte
        setBackground(assets.panel(BACKGROUND));
        getTitleTable().clear();
        pad(30f, 70f, 40f, 70f);

        getContentTable().add(new Label("PAUSED", assets.getSkin(), "pauseTitle")).padBottom(18f);

        getButtonTable().defaults().width(320f).height(76f).pad(0f).minWidth(0f);
        button(new TextButton("Resume", assets.getSkin(), "pausePill"), "resume");
        getButtonTable().row();
        getButtonTable().add().height(26f).row();
        button(new TextButton("Tutorial", assets.getSkin(), "pausePill"), "tutorial");
        getButtonTable().row();
        // Main Menu digerlerinden biraz daha asagida
        getButtonTable().add().height(52f).row();
        button(new TextButton("Main Menu", assets.getSkin(), "pausePill"), "menu");
    }

    @Override
    protected void result(Object object) {
        if ("tutorial".equals(object)) {
            // Tutorial kapaninca pause menusu yeniden acilir.
            new TutorialDialog(assets, new Runnable() {
                @Override
                public void run() {
                    new PauseMenuDialog(game, stage).show(stage);
                }
            }).show(stage);
        } else if ("menu".equals(object)) {
            game.getMenuController().backToMainMenu();
        }
        // "resume": dialog kendiliginden kapanir.
    }
}
