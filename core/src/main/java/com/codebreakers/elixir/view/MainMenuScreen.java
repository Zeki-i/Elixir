package com.codebreakers.elixir.view;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.ElixirGame;
import com.codebreakers.elixir.controller.MenuController;

// Ana menu: tam ekran gece manzarasi, sol ustte ELIXIR basligi, altinda hap seklinde butonlar.
public class MainMenuScreen extends BaseScreen {
    // Butonlarin ekranin solundan uzakligi ve baslik ile butonlarin boyutlari
    private static final float LEFT = 185f;
    private static final float BIG_WIDTH = 300f;
    private static final float BIG_HEIGHT = 68f;
    private static final float WIDTH = 240f;
    private static final float HEIGHT = 60f;
    private static final float GAP = 6f;

    private MenuController controller;

    public MainMenuScreen(ElixirGame game) {
        super(game);
        controller = game.getMenuController();
        buildLayout();
    }

    private void buildLayout() {
        // Arka plan: baslik ve butonlar olmadan disa aktarilmis manzara resmi
        Image background = new Image(assets.get("menu_bg"));
        background.setScaling(Scaling.fill);
        background.setFillParent(true);
        stage.addActor(background);

        Table root = new Table();
        root.setFillParent(true);
        root.top().left().padLeft(LEFT).padTop(90f);
        stage.addActor(root);

        // Baslik: seffaf arka planli PNG
        Image title = new Image(assets.get("menu_title"));
        title.setScaling(Scaling.fit);
        root.add(title).width(610f).height(130f).left().padLeft(45f).padBottom(30f).row();

        TextButton newGame = new TextButton("NEW GAME", assets.getSkin(), "menuPillYellow");
        newGame.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                controller.newGame();
            }
        });
        root.add(newGame).width(BIG_WIDTH).height(BIG_HEIGHT).left().padBottom(GAP).row();

        TextButton loadGame = new TextButton("LOAD GAME", assets.getSkin(), "menuPill");
        loadGame.setDisabled(!controller.hasSave());
        loadGame.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                if (!controller.loadGame()) {
                    new InfoDialog("Load Failed", "The save file could not be read.", assets).show(stage);
                }
            }
        });
        root.add(loadGame).width(WIDTH).height(HEIGHT).left().padBottom(GAP).row();

        TextButton lore = new TextButton("LORE", assets.getSkin(), "menuPill");
        lore.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                controller.openLore();
            }
        });
        root.add(lore).width(WIDTH).height(HEIGHT).left().padBottom(GAP).row();

        TextButton tutorial = new TextButton("TUTORIAL", assets.getSkin(), "menuPill");
        tutorial.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                new TutorialDialog(assets, null).show(stage);
            }
        });
        root.add(tutorial).width(WIDTH).height(HEIGHT).left().padBottom(GAP).row();

        TextButton quit = new TextButton("QUIT", assets.getSkin(), "menuPill");
        quit.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                controller.quit();
            }
        });
        root.add(quit).width(WIDTH).height(HEIGHT).left().row();

        // Sag alt kosede muzik ac/kapa butonu (tasarimda yok, istenirse silinebilir)
        Table corner = new Table();
        corner.setFillParent(true);
        corner.bottom().right().pad(16f);
        corner.add(TopBar.createMusicButton(game)).width(140f).height(40f);
        stage.addActor(corner);
    }
}
