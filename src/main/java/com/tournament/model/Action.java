package com.tournament.model;

public enum Action {
    ATTACK("Normal attack"),
    SPECIAL("Special action");

    private final String displayName;

    Action(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
