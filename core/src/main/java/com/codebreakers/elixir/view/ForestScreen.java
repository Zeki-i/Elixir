package com.codebreakers.elixir.view;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.ElixirGame;
import com.codebreakers.elixir.controller.ForestController;
import com.codebreakers.elixir.model.ExplorationTrip;
import com.codebreakers.elixir.model.Forest;
import com.codebreakers.elixir.model.ForestLayer;
import com.codebreakers.elixir.model.GameSession;
import com.codebreakers.elixir.model.IngredientType;
import com.codebreakers.elixir.model.TileOutcome;

import java.util.EnumMap;
import java.util.Map;

// Orman ekrani: solda layer listesi, ortada arama grid'i, sagda enerji ve bulgular.
public class ForestScreen extends BaseScreen {
    private GameSession session;
    private ForestController controller;

    private TopBar topBar;
    private ForestLayersPanel layersPanel;
    private SearchGridView gridView;
    private EnergyPanel energyPanel;
    private FindingsPanel findingsPanel;
    private Label messageLabel;
    private Table towerTable;

    public ForestScreen(ElixirGame game) {
        super(game);
        session = game.getSession();
        controller = game.getForestController();
        buildLayout();
        refresh();
    }

    @Override
    public void show() {
        super.show();
        // Aktif bir tur yoksa ormanda kalinamaz.
        if (session.getCurrentTrip() == null) {
            game.showShop();
        }
    }

    @Override
    protected String getMusicFile() {
        return MusicPlayer.FOREST;
    }

    private void buildLayout() {
        Table root = new Table();
        root.setFillParent(true);
        root.setBackground(assets.solid(Assets.BACKGROUND));
        root.top().pad(10f);
        stage.addActor(root);

        // Ormanda Save butonu yok (onSave = null).
        topBar = new TopBar(game, stage, null);
        root.add(topBar).growX().height(56f).colspan(3).row();

        // Sol: Forest Layers
        layersPanel = new ForestLayersPanel(assets, session.getForest(), this);
        root.add(layersPanel).width(290f).top().padTop(10f);

        // Orta: altin cerceveli arama grid'i, altinda kisa mesaj, saginda Aether Tower
        Table middle = new Table();
        middle.top();

        Table gridColumn = new Table();
        Table gridBox = new Table();
        gridBox.setBackground(assets.goldFrame());
        gridBox.pad(12f);
        gridView = new SearchGridView(assets, this);
        gridBox.add(gridView);
        gridColumn.add(gridBox).row();
        messageLabel = new Label("Click a glowing tile to search it.", assets.getSkin(), "creamDim");
        messageLabel.setAlignment(Align.center);
        messageLabel.setWrap(true);
        gridColumn.add(messageLabel).width(340f).height(22f).padTop(4f);
        middle.add(gridColumn).top();

        // Aether Tower: sadece 5. layer'dayken gorunur.
        towerTable = new Table();
        Image tower = new Image(assets.get("tower"));
        tower.setScaling(Scaling.fit);
        towerTable.add(tower).size(96f, 128f).row();
        TextButton towerButton = new TextButton("Aether Tower", assets.getSkin(), "gold");
        towerButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                new BuyStoneDialog(game).show(stage);
            }
        });
        towerTable.add(towerButton).width(150f).height(44f);
        middle.add(towerTable).width(160f).top().padLeft(12f).padTop(200f);

        root.add(middle).expandX().top().padTop(10f);

        // Sag: enerji, bulgular ve Return to Shop
        Table right = new Table();
        right.top();
        energyPanel = new EnergyPanel(assets);
        right.add(energyPanel).width(330f).row();
        findingsPanel = new FindingsPanel(assets);
        right.add(findingsPanel).width(330f).padTop(12f).row();
        TextButton returnButton = new TextButton("Return to Shop", assets.getSkin(), "big");
        returnButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                controller.returnToShop();
            }
        });
        right.add(returnButton).width(330f).height(72f).padTop(12f);
        root.add(right).width(330f).top().padTop(10f);
    }

    public void refresh() {
        topBar.refresh();
        layersPanel.refresh();

        Forest forest = session.getForest();
        ExplorationTrip trip = session.getCurrentTrip();
        gridView.refresh(forest, trip);
        if (trip != null) {
            energyPanel.refresh(trip.getEnergy());
            findingsPanel.refresh(trip.getFindings());
        }

        boolean onLastLayer = forest.getCurrentLayerIndex() == Forest.LAYER_COUNT - 1;
        towerTable.setVisible(onLastLayer && forest.isFinalLayerUnlocked());
    }

    public void showMessage(String text) {
        messageLabel.setText(text);
    }

    public void onTileClicked(int row, int col) {
        // Hayvan saldirisi bulgulari siler; pencerede "LOST" listesini gostermek icin once kopyala.
        Map<IngredientType, Integer> before = new EnumMap<>(IngredientType.class);
        ExplorationTrip current = session.getCurrentTrip();
        if (current != null) {
            before.putAll(current.getFindings());
        }

        TileOutcome outcome = controller.searchTile(row, col);
        if (outcome == null) {
            return;
        }
        showMessage(outcome.getDescription());
        refresh();

        // Tur saldiri ya da enerji bitmesiyle sona erdiyse bilgi ver.
        ExplorationTrip trip = session.getCurrentTrip();
        if (trip != null && !trip.isActive()) {
            new TripEndDialog(game, trip.getEndReason(), before, trip.getFindings()).show(stage);
        }
    }

    public void onLayerClicked(int index) {
        Forest forest = session.getForest();
        ForestLayer layer = forest.getLayer(index);
        if (layer.isUnlocked()) {
            controller.switchLayer(index);
            showMessage("You moved to " + layer.getName() + ". Switching layers costs no energy.");
            refresh();
        } else if (layer == forest.getNextLockedLayer()) {
            new UnlockLayerDialog(game, layer, this).show(stage);
        } else {
            new InfoDialog("Locked", "You have to unlock the layers before this one first.", assets).show(stage);
        }
    }
}
