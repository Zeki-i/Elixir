package com.codebreakers.elixir.view;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.codebreakers.elixir.model.ExplorationTrip;
import com.codebreakers.elixir.model.Forest;
import com.codebreakers.elixir.model.ForestLayer;
import com.codebreakers.elixir.model.SearchGrid;
import com.codebreakers.elixir.model.Tile;

import java.util.List;

public class SearchGridView extends Table {
    private TileView[][] tileViews;

    public SearchGridView(Assets assets, ForestScreen screen) {
        tileViews = new TileView[SearchGrid.ROWS][SearchGrid.COLS];
        for (int r = 0; r < SearchGrid.ROWS; r++) {
            for (int c = 0; c < SearchGrid.COLS; c++) {
                tileViews[r][c] = new TileView(assets, r, c, screen);
                add(tileViews[r][c]).size(TileView.SIZE).pad(3f);
            }
            row();
        }
    }

    public void refresh(Forest forest, ExplorationTrip trip) {
        ForestLayer layer = forest.getCurrentLayer();
        SearchGrid grid = layer.getGrid();
        int charRow = layer.getCharacterRow();
        int charCol = layer.getCharacterCol();

        // Tur bittiyse ya da enerji kalmadiysa hicbir tile secilemez.
        List<Tile> selectable = null;
        if (trip != null && trip.isActive() && trip.getEnergy() > 0) {
            selectable = grid.getSelectableTiles(charRow, charCol);
        }

        for (int r = 0; r < SearchGrid.ROWS; r++) {
            for (int c = 0; c < SearchGrid.COLS; c++) {
                Tile tile = grid.getTile(r, c);
                boolean canClick = selectable != null && selectable.contains(tile);
                boolean hasCharacter = r == charRow && c == charCol;
                tileViews[r][c].setState(tile, forest.getCurrentLayerIndex(), canClick, hasCharacter);
            }
        }
    }
}
