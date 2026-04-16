package com.tournament.model;

public class Mage extends Hero {

    private static final int HEALTH      = 80;
    private static final int ATTACK      = 35;
    private static final int DEFENSE     = 5;
    private static final int SPEED       = 40;
    private static final int HEAL_CHANCE = 30;  // 30 %
    private static final int HEAL_AMOUNT = 20;

    public Mage(String name) {
        super(name, HEALTH, ATTACK, DEFENSE, SPEED, HeroType.MAGE);
    }

    /**
     * 30% chance to heal self for 20 HP (capped at max HP), otherwise normal attack.
     * When healing, no damage is dealt to target; damageDealt = 0.
     */
    @Override
    public ActionResult performSpecialAction(Hero target) throws HeroDeadException {
        int roll = random.nextInt(100) + 1;
        if (roll <= HEAL_CHANCE) {
            int hpBefore = this.health;
            this.heal(HEAL_AMOUNT);
            int actualHeal = this.health - hpBefore;
            return new ActionResult(Action.SPECIAL, 0, actualHeal, true, "HEALING!");
        } else {
            int damage = calculateNormalDamage(target);
            target.takeDamage(damage);
            return new ActionResult(Action.ATTACK, damage, 0, false, "Normal attack");
        }
    }
}
