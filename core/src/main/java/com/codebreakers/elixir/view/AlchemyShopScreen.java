package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.ElixirGame;
import com.codebreakers.elixir.controller.ShopController;
import com.codebreakers.elixir.model.Customer;
import com.codebreakers.elixir.model.GameSession;
import com.codebreakers.elixir.model.PotionType;

// Dukkan ekrani: ust bar, musteri alani (bej) ve koyu kahve is alani.
// Is alani: [Malzemeler + Go to forest] [Kazan] [Iksir rafi + End day]
// Not: Layer acma artik sadece orman ekranindaki layer listesinden yapiliyor.
public class AlchemyShopScreen extends BaseScreen {
    private static final float GAP = 14f;

    private GameSession session;
    private ShopController controller;

    private TopBar topBar;
    private CustomerPanel customerPanel;
    private IngredientsPanel ingredientsPanel;
    private CauldronPanel cauldronPanel;
    private PotionShelfPanel potionShelfPanel;
    private TextButton forestButton;
    private Image forestIcon;

    public AlchemyShopScreen(ElixirGame game) {
        super(game);
        session = game.getSession();
        controller = game.getShopController();
        buildLayout();
        refresh();
    }

    @Override
    protected String getMusicFile() {
        return MusicPlayer.SHOP;
    }

    private void buildLayout() {
        Table root = new Table();
        root.setFillParent(true);
        root.setBackground(assets.solid(Assets.BACKGROUND));
        root.top().pad(10f);
        stage.addActor(root);

        topBar = new TopBar(game, stage, new Runnable() {
            @Override
            public void run() {
                saveGame();
            }
        });
        root.add(topBar).growX().height(56f).row();

        // Musteri alani: bej serit, koyu kahve baslik
        Table customerArea = new Table();
        customerArea.setBackground(assets.solid(Assets.BEIGE));
        customerArea.pad(6f, 8f, 8f, 8f);
        customerArea.add(new Label("Customers Today", assets.getSkin(), "brownHeader")).left().padLeft(6f).padBottom(2f).row();
        customerPanel = new CustomerPanel(assets, session, this);
        customerArea.add(customerPanel);
        root.add(customerArea).growX().row();

        // Is alani: koyu kahve zemin uzerinde uc lacivert panel
        Table workArea = new Table();
        workArea.setBackground(assets.solid(Assets.BROWN));
        workArea.pad(6f, 8f, 6f, 8f);
        workArea.defaults().top();

        ingredientsPanel = new IngredientsPanel(assets, session.getPlayer().getInventory());
        cauldronPanel = new CauldronPanel(assets, session.getShop().getCauldron(),
                session.getPlayer().getInventory(), this);
        potionShelfPanel = new PotionShelfPanel(assets, session.getPlayer().getInventory());

        Table left = new Table();
        left.add(ingredientsPanel).width(288f).growY().row();
        left.add(createForestButton()).width(200f).height(48f).padTop(8f);
        workArea.add(left).growY().padRight(GAP);

        workArea.add(cauldronPanel).width(634f).growY().padRight(GAP);

        Table right = new Table();
        right.add(potionShelfPanel).width(294f).growY().row();
        right.add(createEndDayButton()).width(170f).height(48f).padTop(8f);
        workArea.add(right).growY();

        root.add(workArea).growX().expandY().fillY().row();
    }

    private TextButton createForestButton() {
        forestButton = new TextButton("Go to forest", assets.getSkin(), "forest");
        // Yazinin soluna agac ikonu: butonun icerigini ikon + yazi olarak yeniden diz
        forestIcon = new Image(assets.get("trees"));
        forestIcon.setScaling(Scaling.fit);
        forestButton.clearChildren();
        forestButton.add(forestIcon).size(24f).padRight(8f);
        forestButton.add(forestButton.getLabel());
        forestButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                controller.goToForest();
            }
        });
        return forestButton;
    }

    private TextButton createEndDayButton() {
        TextButton endDayButton = new TextButton("End day", assets.getSkin(), "outlineGold");
        Image moon = new Image(assets.get("moon"));
        moon.setScaling(Scaling.fit);
        moon.setColor(Assets.CREAM);
        endDayButton.clearChildren();
        endDayButton.add(moon).size(22f).padRight(8f);
        endDayButton.add(endDayButton.getLabel());
        endDayButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                endDay();
            }
        });
        return endDayButton;
    }

    public void refresh() {
        topBar.refresh();
        customerPanel.refresh();
        ingredientsPanel.refresh();
        cauldronPanel.refresh();
        potionShelfPanel.refresh();

        // Bugunku tur kullanildiysa (ya da oyun bittiyse) buton ve ikonu kararir
        boolean canGo = session.canGoToForest();
        forestButton.setDisabled(!canGo);
        if (canGo) {
            forestIcon.setColor(Assets.BROWN);
        } else {
            forestIcon.setColor(Color.valueOf("6b5d44"));
        }
    }

    public void sellTo(Customer customer) {
        controller.sell(customer);
        refresh();
    }

    public void brew(PotionType potion) {
        controller.brew(potion);
        refresh();
    }

    private void saveGame() {
        if (controller.saveGame()) {
            new InfoDialog("Saved", "Your game was saved. You can continue it with Load Game.", assets).show(stage);
        } else {
            new InfoDialog("Error", "The game could not be saved.", assets).show(stage);
        }
    }

    private void endDay() {
        if (controller.endDay()) {
            refresh();
        }
    }
}
