package com.tournament.model;

import java.util.Random;

public abstract class Hero implements Attackable {

    protected final String name;
    protected int health;
    protected final int maxHealth;
    protected final int attack;
    protected final int defense;
    protected final int speed;
    protected final HeroType type;
    protected final Random random = new Random();

    protected Hero(String name, int health, int attack, int defense, int speed, HeroType type) {
        this.name      = name;
        this.health    = health;
        this.maxHealth = health;
        this.attack    = attack;
        this.defense   = defense;
        this.speed     = speed;
        this.type      = type;
    }

    /**
     * Performs the hero's special action (or normal attack if special did not trigger).
     * Each subclass implements its own logic with the appropriate chance.
     */
    public abstract ActionResult performSpecialAction(Hero target) throws HeroDeadException;

    /**
     * Attackable interface implementation.
     * Checks that the hero is alive, then delegates to performSpecialAction.
     */
    @Override
    public ActionResult attack(Hero target) throws HeroDeadException {
        if (!isAlive()) {
            throw new HeroDeadException(this);
        }
        if (!target.isAlive()) {
            throw new HeroDeadException(target);
        }
        return performSpecialAction(target);
    }

    public void takeDamage(int damage) {
        this.health = Math.max(0, this.health - damage);
    }

    public void heal(int amount) {
        this.health = Math.min(this.health + amount, this.maxHealth);
    }

    public boolean isAlive() {
        return health > 0;
    }

    protected int calculateNormalDamage(Hero target) {
        return Math.max(5, this.attack - target.getDefense());
    }

    /**
     * Factory method: creates a hero of the required type by name and HeroType.
     * To add a new hero (Paladin) — create a new subclass and add one case here,
     * without touching Battle or Tournament.
     */
    public static Hero createHero(String name, HeroType type) {
        return switch (type) {
            case WARRIOR -> new Warrior(name);
            case MAGE    -> new Mage(name);
            case ARCHER  -> new Archer(name);
        };
    }

    public String getName()    { return name; }
    public int getHealth()     { return health; }
    public int getMaxHealth()  { return maxHealth; }
    public int getAttack()     { return attack; }
    public int getDefense()    { return defense; }
    public int getSpeed()      { return speed; }
    public HeroType getType()  { return type; }

    @Override
    public String toString() {
        return type.getDisplayName() + " " + name
                + " (HP:" + maxHealth + ", ATK:" + attack
                + ", DEF:" + defense + ", SPD:" + speed + ")";
    }
}
