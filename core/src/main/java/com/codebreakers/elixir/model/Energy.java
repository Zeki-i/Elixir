package com.codebreakers.elixir.model;

public class Energy {
    public static final int MAX_ENERGY = 8;

    private int current;

    public Energy() {
        current = MAX_ENERGY;
    }

    public boolean consume() {
        if (current <= 0) {
            return false;
        }
        current--;
        return true;
    }

    public void drainAll() {
        current = 0;
    }

    public void refill() {
        current = MAX_ENERGY;
    }

    public boolean isEmpty() {
        return current == 0;
    }

    public int getCurrent() {
        return current;
    }
}
