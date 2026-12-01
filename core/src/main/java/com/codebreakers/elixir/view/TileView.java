package com.codebreakers.elixir.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.Tooltip;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.model.AnimalAttack;
import com.codebreakers.elixir.model.IngredientFound;
import com.codebreakers.elixir.model.Tile;
import com.codebreakers.elixir.model.TileOutcome;

// Arama grid'indeki tek bir tile. Kendi kendini cizer.
public class TileView extends Actor {
    public static final float SIZE = 56f;

    // Her layer'in kapali tile rengi ve elmas rengi (index 0..4)
    private static final Color[] LAYER_TILE = {
        Color.valueOf("45563d"),   // Layer 1: yesil
        Color.valueOf("463b5e"),   // Layer 2: mor
        Color.valueOf("293948"),   // Layer 3: koyu lacivert
        Color.valueOf("465a6b"),   // Layer 4: gri-mavi
        Color.valueOf("5c556b")    // Layer 5: gri-lila
    };
    private static final Color[] LAYER_DIAMOND = {
        Color.valueOf("6e9a52"),
        Color.valueOf("5a4b7a"),
        Color.valueOf("384567"),
        Color.valueOf("7cb0c6"),
        Color.valueOf("d4c6ec")
    };
    private static final Color REVEALED = Color.valueOf("efe0b8");
    private static final Color EMPTY = Color.valueOf("2a2438");
    private static final Color EMPTY_DASH = Color.valueOf("6f6690");
    private static final Color ATTACK = Color.valueOf("7a2630");
    private static final Color BADGE_RING = Color.valueOf("2a2240");

    private Assets assets;
    private int row;
    private int col;
    private Tile tile;
    private int layerIndex;
    private boolean selectable;
    private boolean hasCharacter;
    private ClickListener clickListener;
    private Tooltip<Table> tooltip;
    private boolean tooltipAdded;

    public TileView(Assets assets, int row, int col, final ForestScreen screen) {
        this.assets = assets;
        this.row = row;
        this.col = col;
        setSize(SIZE, SIZE);

        clickListener = new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (selectable) {
                    screen.onTileClicked(TileView.this.row, TileView.this.col);
                }
            }
        };
        addListener(clickListener);

        tooltip = new Tooltip<>(createTooltipContent(assets));
        tooltipAdded = false;
    }

    // Ipucu kutusu: el ikonu, "Search this tile \u00b7", kristal ve "\u22121"
    private static Table createTooltipContent(Assets assets) {
        Table box = new Table();
        box.setBackground(assets.goldFrame());
        box.pad(8f, 16f, 8f, 16f);

        Image tap = new Image(assets.get("tap"));
        tap.setScaling(Scaling.fit);
        tap.setColor(Assets.CREAM);
        box.add(tap).size(24f).padRight(10f);
        box.add(new Label("Search this tile \u00b7", assets.getSkin(), "creamBold")).padRight(8f);
        Image crystal = new Image(assets.get("crystal_full"));
        crystal.setScaling(Scaling.fit);
        box.add(crystal).size(16f, 22f).padRight(8f);
        box.add(new Label("\u22121", assets.getSkin(), "creamBold"));
        return box;
    }

    public void setState(Tile tile, int layerIndex, boolean selectable, boolean hasCharacter) {
        this.tile = tile;
        this.layerIndex = Math.max(0, Math.min(layerIndex, LAYER_TILE.length - 1));
        this.selectable = selectable;
        this.hasCharacter = hasCharacter;

        // Tooltip sadece secilebilir tile'larda gosterilir.
        if (selectable && !tooltipAdded) {
            addListener(tooltip);
            tooltipAdded = true;
        } else if (!selectable && tooltipAdded) {
            removeListener(tooltip);
            tooltip.hide();
            tooltipAdded = false;
        }
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        if (tile == null) {
            return;
        }
        float x = getX();
        float y = getY();
        float w = getWidth();
        float h = getHeight();
        Color oldColor = batch.getColor().cpy();

        if (hasCharacter) {
            // Simyacinin tile'i: krem zemin, portre ve buldugu seyin rozeti
            drawTile(batch, REVEALED, x, y, w, h, parentAlpha);
            drawTexture(batch, assets.get("alchemist"), x + 3f, y + 3f, w - 6f, h - 6f, parentAlpha);
            Texture badge = outcomeIcon();
            if (badge != null) {
                float b = 24f;
                float bx = x + w - b + 4f;
                float by = y - 4f;
                drawCircle(batch, BADGE_RING, bx - 2f, by - 2f, b + 4f, parentAlpha);
                drawCircle(batch, REVEALED, bx, by, b, parentAlpha);
                drawTexture(batch, badge, bx + 3f, by + 3f, b - 6f, b - 6f, parentAlpha);
            }
        } else if (tile.isFaceDown()) {
            Color base = LAYER_TILE[layerIndex];
            Color diamond = LAYER_DIAMOND[layerIndex];
            if (selectable) {
                // Layer'in elmas renginde hafif isik halesi; tile biraz daha acik
                boolean over = clickListener.isOver();
                float glowAlpha = over ? 0.65f : 0.35f;
                batch.setColor(diamond.r, diamond.g, diamond.b, glowAlpha * parentAlpha);
                batch.draw(assets.getGlowTexture(), x - 10f, y - 10f, w + 20f, h + 20f);
                Color light = base.cpy().lerp(Color.WHITE, over ? 0.24f : 0.12f);
                drawTile(batch, light, x, y, w, h, parentAlpha);
            } else {
                drawTile(batch, base, x, y, w, h, parentAlpha);
            }
            float d = 26f;
            batch.setColor(diamond.r, diamond.g, diamond.b, parentAlpha);
            batch.draw(assets.getDiamondLine(), x + (w - d) / 2f, y + (h - d) / 2f, d, d);
        } else {
            TileOutcome outcome = tile.getOutcome();
            if (outcome instanceof IngredientFound) {
                drawTile(batch, REVEALED, x, y, w, h, parentAlpha);
                Texture icon = assets.getIngredientIcon(((IngredientFound) outcome).getIngredient());
                drawTexture(batch, icon, x + 6f, y + 6f, w - 12f, h - 12f, parentAlpha);
            } else if (outcome instanceof AnimalAttack) {
                drawTile(batch, ATTACK, x, y, w, h, parentAlpha);
                drawTexture(batch, assets.get("animal_attack"), x + 6f, y + 6f, w - 12f, h - 12f, parentAlpha);
            } else {
                // Bos tile: koyu zemin uzerinde uzun tire
                drawTile(batch, EMPTY, x, y, w, h, parentAlpha);
                assets.bigFont.setColor(EMPTY_DASH);
                assets.bigFont.draw(batch, "\u2013", x, y + h / 2f + 12f, w, Align.center, false);
                assets.bigFont.setColor(Color.WHITE);
            }
        }

        batch.setColor(oldColor);
    }

    // Tile'da bulunan seyin ikonu (bos ya da kapaliysa null).
    private Texture outcomeIcon() {
        if (tile.isFaceDown()) {
            return null;
        }
        TileOutcome outcome = tile.getOutcome();
        if (outcome instanceof IngredientFound) {
            return assets.getIngredientIcon(((IngredientFound) outcome).getIngredient());
        }
        if (outcome instanceof AnimalAttack) {
            return assets.get("animal_attack");
        }
        return null;
    }

    private void drawTile(Batch batch, Color color, float x, float y, float w, float h, float parentAlpha) {
        batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
        assets.getTilePatch().draw(batch, x, y, w, h);
    }

    private void drawCircle(Batch batch, Color color, float x, float y, float size, float parentAlpha) {
        batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
        batch.draw(assets.getCircleTexture(), x, y, size, size);
    }

    private void drawTexture(Batch batch, Texture texture, float x, float y, float w, float h, float parentAlpha) {
        batch.setColor(1f, 1f, 1f, parentAlpha);
        batch.draw(texture, x, y, w, h);
    }
}
