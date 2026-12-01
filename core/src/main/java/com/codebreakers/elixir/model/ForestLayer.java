package com.codebreakers.elixir.model;

public class ForestLayer {
    private int number;
    private String name;
    private int unlockCost;
    private boolean unlocked;
    private SearchGrid grid;
    private DropTable dropTable;
    private int characterRow;
    private int characterCol;

    public ForestLayer(int number, String name, int unlockCost, DropTable dropTable) {
        this.number = number;
        this.name = name;
        this.unlockCost = unlockCost;
        this.dropTable = dropTable;
        this.unlocked = false;
        this.grid = new SearchGrid();
        this.characterRow = 0;
        this.characterCol = 0;
    }

    public void unlock() {
        unlocked = true;
    }

    public boolean isUnlocked() {
        return unlocked;
    }

    public void moveCharacterTo(int row, int col) {
        characterRow = row;
        characterCol = col;
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public int getUnlockCost() {
        return unlockCost;
    }

    public SearchGrid getGrid() {
        return grid;
    }

    public DropTable getDropTable() {
        return dropTable;
    }

    public int getCharacterRow() {
        return characterRow;
    }

    public int getCharacterCol() {
        return characterCol;
    }
}
