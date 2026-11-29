package com.codebreakers.elixir;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.codebreakers.elixir.ElixirGame;
import com.codebreakers.elixir.controller.ShopController;
import com.codebreakers.elixir.model.Customer;
import com.codebreakers.elixir.model.ForestLayer;
import com.codebreakers.elixir.model.GameSession;
import com.codebreakers.elixir.model.PotionType;

public class AlchemyShopScreen extends BaseScreen {
    private GameSession session;
    private ShopController controller;
    private TopBar topBar;
    private CustomerPanel customerPanel;
    private IngredientsPanel ingredientsPanel;
    private CauldronPanel cauldronPanel;
    private PotionShelfPanel potionShelfPanel;
    private TextButton forestButton;
    private TextButton unlockButton;
    private Label unlockLabel;
    private Label messageLabel;

    public AlchemyShopScreen(ElixirGame game) {
        super(game);
        session = game.getSession();
        controller = game.getShopController();
        buildLayout();
        refresh();
    }

    protected String getMusicFile() {
        return "music/music_shop.ogg";
    }

    private void buildLayout() {
        Table root = new Table();
        root.setFillParent(true);
        root.setBackground(assets.solid(Assets.BACKGROUND));
        root.top().pad(10);
        stage.addActor(root);

        // Inferred callback body: AlchemyShopScreen$1.class was unavailable.
        topBar = new TopBar(game, stage, new Runnable() {
            @Override
            public void run() {
                saveGame();
            }
        });
        root.add(topBar).growX().height(56).row();

        Table customerArea = new Table();
        customerArea.add(new Label("Today's Customers", assets.getSkin(), "gold"))
                .left().padLeft(6).row();
        customerPanel = new CustomerPanel(assets, session, this);
        customerArea.add(customerPanel);
        root.add(customerArea).padTop(6).row();

        Table workArea = new Table();
        workArea.defaults().top().fillY().padLeft(4).padRight(4);
        ingredientsPanel = new IngredientsPanel(assets, session.getPlayer().getInventory());
        cauldronPanel = new CauldronPanel(assets, session.getShop().getCauldron(),
                session.getPlayer().getInventory(), this);
        potionShelfPanel = new PotionShelfPanel(assets, session.getPlayer().getInventory());
        workArea.add(ingredientsPanel).width(250);
        workArea.add(cauldronPanel).width(560);
        workArea.add(potionShelfPanel).width(230);
        workArea.add(buildActionsPanel()).width(190);
        root.add(workArea).padTop(8).expandY().fillY().row();
    }

    private Table buildActionsPanel() {
        Table actions = new Table();
        actions.setBackground(assets.panel(Assets.PANEL));
        actions.pad(10);
        actions.top();
        actions.defaults().width(170).padBottom(8);

        forestButton = new TextButton("Go to Forest", assets.getSkin(), "big");
        forestButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                controller.goToForest();
            }
        });
        actions.add(forestButton).height(64).row();

        TextButton endDayButton = new TextButton("End Day", assets.getSkin(), "red");
        // Inferred listener: AlchemyShopScreen$3.class was unavailable.
        endDayButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                endDay();
            }
        });
        actions.add(endDayButton).height(46).row();

        actions.add(new Label("Forest Layers", assets.getSkin(), "gold")).padTop(12).row();
        unlockLabel = new Label("", assets.getSkin(), "small");
        unlockLabel.setWrap(true);
        unlockLabel.setAlignment(Align.center);
        actions.add(unlockLabel).row();

        unlockButton = new TextButton("Unlock", assets.getSkin(), "gold");
        // Inferred listener: AlchemyShopScreen$4.class was unavailable.
        unlockButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                unlockLayer();
            }
        });
        actions.add(unlockButton).height(40).row();

        messageLabel = new Label("", assets.getSkin(), "small");
        messageLabel.setWrap(true);
        messageLabel.setAlignment(Align.center);
        actions.add(messageLabel).padTop(10).row();
        return actions;
    }

    public void refresh() {
        topBar.refresh();
        customerPanel.refresh();
        ingredientsPanel.refresh();
        cauldronPanel.refresh();
        potionShelfPanel.refresh();

        boolean canGo = session.canGoToForest();
        forestButton.setDisabled(!canGo);
        forestButton.setText(canGo ? "Go to Forest" : "Trip Used");

        ForestLayer next = session.getForest().getNextLockedLayer();
        if (next == null) {
            unlockLabel.setText("All layers are open.");
            unlockButton.setVisible(false);
        } else {
            unlockLabel.setText("Next: " + next.getName());
            unlockButton.setText("Unlock (" + next.getUnlockCost() + " gold)");
            unlockButton.setVisible(true);
            unlockButton.setDisabled(!session.getPlayer().canAfford(next.getUnlockCost()));
        }
    }

    private void showMessage(String text) {
        messageLabel.setText(text);
    }

    public void sellTo(Customer customer) {
        int payment = customer.getPayment();
        if (controller.sell(customer)) {
            showMessage("Sold to " + customer.getName() + " for " + payment + " gold.");
        }
        refresh();
    }

    public void brew(PotionType potion) {
        if (controller.brew(potion)) {
            showMessage("Brewed a " + potion.getDisplayName() + ".");
        }
        refresh();
    }

    private void saveGame() {
        if (controller.saveGame()) {
            new InfoDialog("Saved", "Your game was saved. You can continue it with Load Game.", assets)
                    .show(stage);
        } else {
            new InfoDialog("Error", "The game could not be saved.", assets).show(stage);
        }
    }

    private void unlockLayer() {
        ForestLayer next = session.getForest().getNextLockedLayer();
        if (next == null) {
            return;
        }
        String name = next.getName();
        if (controller.unlockNextLayer()) {
            showMessage(name + " is unlocked!");
        } else {
            showMessage("Not enough gold.");
        }
        refresh();
    }

    private void endDay() {
        if (controller.endDay()) {
            showMessage("A new day begins. Energy restored.");
            refresh();
        }
    }
}