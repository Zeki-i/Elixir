package com.codebreakers.elixir.model;

public class Tile {
    private int row;
    private int col;
    private boolean revealed;
    private TileOutcome outcome;

    public Tile(int row, int col) {
        this.row = row;
        this.col = col;
        this.revealed = false;
        this.outcome = null;
    }

    public void reveal(TileOutcome outcome) {
        revealed = true;
        this.outcome = outcome;
    }

    public void reset() {
        revealed = false;
        outcome = null;
    }

    public boolean isFaceDown() {
        return !revealed;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public TileOutcome getOutcome() {
        return outcome;
    }
}
