package com.tournament.model;

public enum HeroType {
    WARRIOR("Warrior"),
    MAGE("Mage"),
    ARCHER("Archer");

    private final String displayName;

    HeroType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
