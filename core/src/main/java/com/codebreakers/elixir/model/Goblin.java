package com.codebreakers.elixir.model;

public class Goblin extends Customer {

    public Goblin() {
        super(PotionType.DREAM, 100);
    }

    @Override
    public CustomerType getType() {
        return CustomerType.GOBLIN;
    }

    @Override
    public String getDialogue() {
        return "Give me a Dream Potion. Only a Dream Potion!";
    }
}
