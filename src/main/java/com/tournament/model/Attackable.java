package com.tournament.model;

public interface Attackable {
    ActionResult attack(Hero target) throws HeroDeadException;
}
