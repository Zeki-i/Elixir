package com.codebreakers.elixir.model;

public class Eros extends Customer {

    public Eros() {
        super(PotionType.LOVE, 500);
    }

    @Override
    public CustomerType getType() {
        return CustomerType.EROS;
    }

    @Override
    public String getDialogue() {
        return "My arrows are not enough anymore. I need a Love Potion.";
    }
}
