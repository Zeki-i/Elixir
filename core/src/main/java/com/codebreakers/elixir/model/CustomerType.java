package com.codebreakers.elixir.model;

public enum CustomerType {
    DWARF("Dwarf", PotionType.GROWTH, 30),
    GOBLIN("Goblin", PotionType.DREAM, 100),
    DRAGON("Dragon", PotionType.FIRE, 250),
    EROS("Eros", PotionType.LOVE, 500),
    UGLY_WITCH("Ugly Witch", PotionType.BEAUTY, 1000);

    private final String displayName;
    private final PotionType potion;
    private final int payment;

    CustomerType(String displayName, PotionType potion, int payment) {
        this.displayName = displayName;
        this.potion = potion;
        this.payment = payment;
    }

    public String getDisplayName() {
        return displayName;
    }

    public PotionType getPotion() {
        return potion;
    }

    public int getPayment() {
        return payment;
    }

    public static CustomerType buyerOf(PotionType potion) {
        for (CustomerType type : values()) {
            if (type.potion == potion) {
                return type;
            }
        }
        return DWARF;
    }
}
