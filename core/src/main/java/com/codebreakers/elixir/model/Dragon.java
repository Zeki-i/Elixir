package com.codebreakers.elixir.model;

public class Dragon extends Customer {

    public Dragon() {
        super(PotionType.FIRE, 250);
    }

    @Override
    public CustomerType getType() {
        return CustomerType.DRAGON;
    }

    @Override
    public String getDialogue() {
        return "My flame is getting weak. A Fire Potion will keep it burning.";
    }
}
