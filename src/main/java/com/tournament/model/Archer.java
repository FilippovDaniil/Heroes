package com.tournament.model;

public class Archer extends Hero {

    private static final int HEALTH              = 100;
    private static final int ATTACK              = 20;
    private static final int DEFENSE             = 8;
    private static final int SPEED               = 60;
    private static final int PRECISE_SHOT_CHANCE = 20;  // 20 %

    public Archer(String name) {
        super(name, HEALTH, ATTACK, DEFENSE, SPEED, HeroType.ARCHER);
    }

    /**
     * 20% chance of precise shot (ignores target defense, damage = attack),
     * otherwise normal attack.
     */
    @Override
    public ActionResult performSpecialAction(Hero target) throws HeroDeadException {
        int roll = random.nextInt(100) + 1;
        if (roll <= PRECISE_SHOT_CHANCE) {
            int damage = Math.max(5, this.attack);  // игнорируем defense
            target.takeDamage(damage);
            return new ActionResult(Action.SPECIAL, damage, 0, true, "PRECISE SHOT!");
        } else {
            int damage = calculateNormalDamage(target);
            target.takeDamage(damage);
            return new ActionResult(Action.ATTACK, damage, 0, false, "Normal attack");
        }
    }
}
