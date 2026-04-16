package com.tournament.model;

public class ActionResult {

    private final Action actionType;
    private final int damageDealt;
    private final int healingDone;
    private final boolean specialFired;
    private final String description;

    public ActionResult(Action actionType, int damageDealt, int healingDone,
                        boolean specialFired, String description) {
        this.actionType = actionType;
        this.damageDealt = damageDealt;
        this.healingDone = healingDone;
        this.specialFired = specialFired;
        this.description = description;
    }

    public Action getActionType()   { return actionType; }
    public int getDamageDealt()     { return damageDealt; }
    public int getHealingDone()     { return healingDone; }
    public boolean isSpecialFired() { return specialFired; }
    public String getDescription()  { return description; }
}
