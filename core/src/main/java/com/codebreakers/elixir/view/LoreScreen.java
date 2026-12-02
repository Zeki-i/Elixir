package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.ElixirGame;

// Iki sayfalik hikaye ekrani: acik kitap gibi iki krem sayfa.
// Sol sayfada resim, baslik ve alt yazi; sag sayfada hikaye metni ve sayfa noktalari.
public class LoreScreen extends BaseScreen {
    private static final int PAGE_COUNT = 2;
    private static final Color PAGE = Color.valueOf("f9e6c6");
    private static final Color BOOK = Color.valueOf("2a2418");
    private static final Color DOT_ACTIVE = Color.valueOf("fbe18a");
    private static final Color DOT_INACTIVE = Color.valueOf("15110d");

    // [#renk]...[] isaretleri: ilk kisim altin renginde, gerisi koyu
    private static final String GOLD = "[#b8923a]";
    private static final String TEXT_ONE = GOLD
            + "Story of the Elixir game is set in the mystical world named Aethelgard.[] "
            + "Aethelgard is a land ruled by ancient alchemy and forgotten magic. Young alchemist Alex "
            + "came to this land to reach the Philosopher's Stone and save his wife. His wife has fallen ill, "
            + "and there is no cure for her other than the Philosopher's Stone.";
    private static final String TEXT_TWO = GOLD
            + "The doctors say his wife has only 30 days left to live, and the young alchemist must quickly "
            + "unlock all the magical barriers between the layers of the forest[] to obtain the "
            + "Philosopher's Stone located on the fifth layer of the forest. Otherwise, he will lose his wife...";

    private int page;
    private Table root;

    public LoreScreen(ElixirGame game) {
        super(game);
        page = 1;
        root = new Table();
        root.setFillParent(true);
        root.setBackground(assets.solid(Assets.NAVY));
        root.top().pad(20f, 30f, 20f, 30f);
        stage.addActor(root);
        showPage();
    }

    private void showPage() {
        root.clearChildren();

        // Ust satir: ortada LORE, sagda Menu butonu
        root.add().width(170f);
        root.add(new Label("LORE", assets.getSkin(), "loreHeader")).expandX();
        TextButton menuButton = new TextButton("MENU", assets.getSkin(), "menuPillYellow");
        menuButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                game.getMenuController().backToMainMenu();
            }
        });
        root.add(menuButton).width(170f).height(58f).right().row();

        // Orta satir: kitap, sag altinda Next butonu
        root.add().width(170f);
        root.add(createBook()).padTop(14f);
        Table nextColumn = new Table();
        nextColumn.bottom();
        if (page < PAGE_COUNT) {
            nextColumn.add(createNextButton()).width(170f).height(60f);
        }
        root.add(nextColumn).width(170f).fillY().right();
    }

    private Table createBook() {
        Table book = new Table();
        book.setBackground(assets.panel(BOOK));
        book.pad(16f);

        book.add(createLeftPage()).width(410f).height(560f);
        Image dash = new Image(assets.getDashTexture());
        book.add(dash).width(4f).height(520f);
        book.add(createRightPage()).width(410f).height(560f);
        return book;
    }

    private Table createLeftPage() {
        Table left = new Table();
        left.setBackground(assets.panel(PAGE));
        left.pad(20f);

        String title;
        String caption;
        if (page == 1) {
            Image image = new Image(assets.get("lore_aethelgard"));
            image.setScaling(Scaling.fit);
            left.add(image).size(370f, 260f).padBottom(30f).row();
            title = "AETHELGARD";
            caption = "The Aether Tower stands on the highest peak";
        } else {
            Image stone = new Image(assets.get("stone"));
            stone.setScaling(Scaling.fit);
            left.add(stone).size(230f).padBottom(26f).row();
            title = "Philosopher's Stone";
            caption = "A stone which gives infinite life";
        }
        left.add(new Label(title, assets.getSkin(), "loreBigTitle")).row();
        Label captionLabel = new Label(caption, assets.getSkin(), "loreCaption");
        captionLabel.setWrap(true);
        captionLabel.setAlignment(Align.center);
        left.add(captionLabel).width(370f).padTop(6f);
        return left;
    }

    private Table createRightPage() {
        Table right = new Table();
        right.setBackground(assets.panel(PAGE));
        right.pad(50f, 26f, 26f, 26f);
        right.top();

        right.add(new Label("A LAND OF OLD ALCHEMY", assets.getSkin(), "readingDark")).left().row();

        Label body = new Label(page == 1 ? TEXT_ONE : TEXT_TWO, assets.getSkin(), "loreBody");
        body.setWrap(true);
        body.setAlignment(Align.left);
        right.add(body).width(358f).left().padTop(28f).row();

        right.add(createPageDots()).expandY().bottom().right().padBottom(40f);
        return right;
    }

    // Sayfa noktalari: aktif sayfa sari, digeri siyah; noktaya tiklayinca o sayfaya gecer.
    private Table createPageDots() {
        Table dots = new Table();
        for (int i = 1; i <= PAGE_COUNT; i++) {
            final int target = i;
            Table dot = new Table();
            dot.setBackground(assets.circle(i == page ? DOT_ACTIVE : DOT_INACTIVE));
            dot.setTouchable(Touchable.enabled);
            dot.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (page != target) {
                        page = target;
                        showPage();
                    }
                }
            });
            dots.add(dot).size(26f).padRight(8f);
        }
        dots.add(new Label(page + "/" + PAGE_COUNT, assets.getSkin(), "countDark")).padLeft(6f);
        return dots;
    }

    private TextButton createNextButton() {
        TextButton next = new TextButton("NEXT", assets.getSkin(), "menuPillYellow");
        Image arrow = new Image(assets.get("next_arrow"));
        arrow.setScaling(Scaling.fit);
        arrow.setColor(Color.BLACK);
        next.clearChildren();
        next.add(next.getLabel()).padRight(10f);
        next.add(arrow).size(30f, 20f);
        next.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                page++;
                showPage();
            }
        });
        return next;
    }
}
