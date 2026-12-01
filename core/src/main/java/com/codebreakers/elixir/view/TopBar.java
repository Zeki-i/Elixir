package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.ElixirGame;
import com.codebreakers.elixir.model.GameSession;

public class TopBar extends Table {
    private ElixirGame game;
    private Label dayLabel;
    private Label goldLabel;

    private static final Color LINE = Color.valueOf("c8b892");

    // onSave == null ise Save butonu gosterilmez (orman ekrani).
    public TopBar(final ElixirGame game, final Stage stage, final Runnable onSave) {
        this.game = game;
        Assets assets = game.getAssets();

        // Lacivert serit, altinda ince bej cizgi
        setBackground(assets.solid(Assets.NAVY));
        Table row = new Table();
        row.pad(4f, 18f, 4f, 18f);

        // Sol: takvim ikonu + gun
        row.add(createIcon(assets, "calendar")).size(30f).padRight(14f);
        dayLabel = new Label("", assets.getSkin(), "cream");
        row.add(dayLabel).width(150f).left();

        // Altin
        Image coin = new Image(assets.get("coin"));
        coin.setScaling(Scaling.fit);
        row.add(coin).size(32f).padLeft(40f).padRight(14f);
        goldLabel = new Label("", assets.getSkin(), "cream");
        row.add(goldLabel).left().expandX();

        // Sag: Save ve Menu (ici bos, altin cerceveli)
        if (onSave != null) {
            TextButton saveButton = createIconButton(assets, "Save", "save");
            saveButton.addListener(new ChangeListener() {
                @Override
                public void changed(ChangeEvent event, Actor actor) {
                    onSave.run();
                }
            });
            row.add(saveButton).width(130f).height(44f).padRight(24f);
        }

        TextButton menuButton = createIconButton(assets, "Menu", "menu");
        menuButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                new PauseMenuDialog(game, stage).show(stage);
            }
        });
        row.add(menuButton).width(130f).height(44f);

        add(row).grow().row();
        add(new Image(assets.solid(LINE))).growX().height(2f);

        refresh();
    }

    private static Image createIcon(Assets assets, String name) {
        Image icon = new Image(assets.get(name));
        icon.setScaling(Scaling.fit);
        icon.setColor(Assets.CREAM);
        return icon;
    }

    // Altin cerceveli buton: solda ikon, sagda yazi
    private static TextButton createIconButton(Assets assets, String text, String iconName) {
        TextButton button = new TextButton(text, assets.getSkin(), "outlineGold");
        button.clearChildren();
        button.add(createIcon(assets, iconName)).size(20f).padRight(10f);
        button.add(button.getLabel());
        return button;
    }

    public static TextButton createMusicButton(final ElixirGame game) {
        final TextButton musicButton = new TextButton(musicText(game), game.getAssets().getSkin());
        musicButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                game.getMusicPlayer().toggle();
                musicButton.setText(musicText(game));
            }
        });
        return musicButton;
    }

    private static String musicText(ElixirGame game) {
        if (game.getMusicPlayer().isEnabled()) {
            return "Music: On";
        }
        return "Music: Off";
    }

    public void refresh() {
        GameSession session = game.getSession();
        dayLabel.setText("Day " + session.getDayCycle().getCurrentDay() + "/30");
        goldLabel.setText(session.getPlayer().getGold() + " gold");
    }
}
