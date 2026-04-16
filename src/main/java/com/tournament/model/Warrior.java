package com.tournament.model;

public class Warrior extends Hero {

    private static final int    HEALTH          = 120;
    private static final int    ATTACK          = 25;
    private static final int    DEFENSE         = 10;
    private static final int    SPEED           = 50;
    private static final int    CRIT_CHANCE     = 25;   // 25 %
    private static final double CRIT_MULTIPLIER = 1.5;

    public Warrior(String name) {
        super(name, HEALTH, ATTACK, DEFENSE, SPEED, HeroType.WARRIOR);
    }

    /**
     * 25% chance of critical hit (damage x1.5), otherwise normal attack.
     */
    @Override
    public ActionResult performSpecialAction(Hero target) throws HeroDeadException {
        int roll = random.nextInt(100) + 1;
        if (roll <= CRIT_CHANCE) {
            int baseDamage = calculateNormalDamage(target);
            int critDamage = (int) (baseDamage * CRIT_MULTIPLIER);
            target.takeDamage(critDamage);
            return new ActionResult(Action.SPECIAL, critDamage, 0, true, "CRITICAL HIT!");
        } else {
            int damage = calculateNormalDamage(target);
            target.takeDamage(damage);
            return new ActionResult(Action.ATTACK, damage, 0, false, "Normal attack");
        }
    }
}
