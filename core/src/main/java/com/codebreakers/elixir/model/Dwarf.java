package com.codebreakers.elixir.model;

public class Dwarf extends Customer {

    public Dwarf() {
        super(PotionType.GROWTH, 30);
    }

    @Override
    public CustomerType getType() {
        return CustomerType.DWARF;
    }

    @Override
    public String getDialogue() {
        return "The giants keep laughing at me. I need a Growth Potion so I can grow tall!";
    }
}
