package com.codebreakers.elixir.model;

import java.util.ArrayList;
import java.util.List;

public class SearchGrid {
    public static final int ROWS = 10;
    public static final int COLS = 5;

    private Tile[][] tiles;

    public SearchGrid() {
        tiles = new Tile[ROWS][COLS];
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                tiles[r][c] = new Tile(r, c);
            }
        }
    }

    public Tile getTile(int row, int col) {
        return tiles[row][col];
    }

    public boolean isInside(int row, int col) {
        return row >= 0 && row < ROWS && col >= 0 && col < COLS;
    }

    // diagonal tiles count as adjacent, a tile is not adjacent to itself
    public boolean isAdjacent(int r1, int c1, int r2, int c2) {
        if (r1 == r2 && c1 == c2) {
            return false;
        }
        return Math.abs(r1 - r2) <= 1 && Math.abs(c1 - c2) <= 1;
    }

    public boolean hasFaceDownNeighbor(int row, int col) {
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) {
                    continue;
                }
                int r = row + dr;
                int c = col + dc;
                if (isInside(r, c) && tiles[r][c].isFaceDown()) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<Tile> getSelectableTiles(int row, int col) {
        List<Tile> result = new ArrayList<>();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (isSelectable(tiles[r][c], row, col)) {
                    result.add(tiles[r][c]);
                }
            }
        }
        return result;
    }

    public boolean isSelectable(Tile tile, int row, int col) {
        if (!tile.isFaceDown()) {
            return false;
        }
        // the character's own tile is never searched
        if (tile.getRow() == row && tile.getCol() == col) {
            return false;
        }
        if (hasFaceDownNeighbor(row, col)) {
            return isAdjacent(row, col, tile.getRow(), tile.getCol());
        }
        // no face-down neighbor left, so any face-down tile is allowed
        return true;
    }

    public void resetAllTiles() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                tiles[r][c].reset();
            }
        }
    }
}
