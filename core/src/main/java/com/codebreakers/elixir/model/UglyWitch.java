package com.codebreakers.elixir.model;

public class UglyWitch extends Customer {

    public UglyWitch() {
        super(PotionType.BEAUTY, 1000);
    }

    @Override
    public CustomerType getType() {
        return CustomerType.UGLY_WITCH;
    }

    @Override
    public String getDialogue() {
        return "Make me beautiful! I will pay well for a Beauty Potion.";
    }
    }

