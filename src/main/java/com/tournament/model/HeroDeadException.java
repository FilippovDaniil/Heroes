package com.tournament.model;

public class HeroDeadException extends Exception {

    private final Hero deadHero;

    public HeroDeadException(Hero deadHero) {
        super("Hero " + deadHero.getName() + " is dead and cannot perform any actions!");
        this.deadHero = deadHero;
    }

    public Hero getDeadHero() {
        return deadHero;
    }
}
