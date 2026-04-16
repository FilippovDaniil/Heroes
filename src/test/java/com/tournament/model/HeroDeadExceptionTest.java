package com.tournament.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeroDeadExceptionTest {

    @Test
    void attack_deadHeroAttacks_throwsHeroDeadException() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);
        Hero target  = Hero.createHero("Merlin", HeroType.MAGE);

        warrior.takeDamage(warrior.getMaxHealth()); // kill the warrior
        assertFalse(warrior.isAlive());

        assertThrows(HeroDeadException.class, () -> warrior.attack(target));
    }

    @Test
    void attack_targetIsAlreadyDead_throwsHeroDeadException() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);
        Hero target  = Hero.createHero("Merlin", HeroType.MAGE);

        target.takeDamage(target.getMaxHealth()); // kill the target
        assertFalse(target.isAlive());

        assertThrows(HeroDeadException.class, () -> warrior.attack(target));
    }

    @Test
    void heroDeadException_containsReferenceToDeadHero() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);
        Hero target  = Hero.createHero("Merlin", HeroType.MAGE);

        warrior.takeDamage(warrior.getMaxHealth());

        HeroDeadException ex = assertThrows(
                HeroDeadException.class, () -> warrior.attack(target));

        assertSame(warrior, ex.getDeadHero());
        assertTrue(ex.getMessage().contains("Attila"));
    }

    @Test
    void aliveHeroDoesNotThrow_whenAttackingAliveTarget() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);
        Hero target  = Hero.createHero("Merlin", HeroType.MAGE);

        assertDoesNotThrow(() -> warrior.attack(target));
    }
}
