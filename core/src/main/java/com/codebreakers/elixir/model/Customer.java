package com.codebreakers.elixir.model;

public abstract class Customer {
    protected PotionType requestedPotion;
    protected int payment;

    public Customer(PotionType requestedPotion, int payment) {
        this.requestedPotion = requestedPotion;
        this.payment = payment;
    }

    public PotionType getRequestedPotion() {
        return requestedPotion;
    }

    public int getPayment() {
        return payment;
    }

    public String getName() {
        return getType().getDisplayName();
    }

    public abstract CustomerType getType();

    public abstract String getDialogue();
}