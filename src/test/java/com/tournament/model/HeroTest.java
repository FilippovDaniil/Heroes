package com.tournament.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeroTest {

    // ── Factory ─────────────────────────────────────────────────────────────

    @Test
    void createHero_warrior_hasCorrectBaseStats() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);

        assertEquals("Attila",        warrior.getName());
        assertEquals(HeroType.WARRIOR, warrior.getType());
        assertEquals(120, warrior.getMaxHealth());
        assertEquals(120, warrior.getHealth());
        assertEquals(25,  warrior.getAttack());
        assertEquals(10,  warrior.getDefense());
        assertEquals(50,  warrior.getSpeed());
    }

    @Test
    void createHero_mage_hasCorrectBaseStats() {
        Hero mage = Hero.createHero("Merlin", HeroType.MAGE);

        assertEquals(80,  mage.getMaxHealth());
        assertEquals(35,  mage.getAttack());
        assertEquals(5,   mage.getDefense());
        assertEquals(40,  mage.getSpeed());
    }

    @Test
    void createHero_archer_hasCorrectBaseStats() {
        Hero archer = Hero.createHero("Legolas", HeroType.ARCHER);

        assertEquals(100, archer.getMaxHealth());
        assertEquals(20,  archer.getAttack());
        assertEquals(8,   archer.getDefense());
        assertEquals(60,  archer.getSpeed());
    }

    @Test
    void createHero_returnsCorrectSubtype() {
        assertTrue(Hero.createHero("W", HeroType.WARRIOR) instanceof Warrior);
        assertTrue(Hero.createHero("M", HeroType.MAGE)    instanceof Mage);
        assertTrue(Hero.createHero("A", HeroType.ARCHER)  instanceof Archer);
    }

    // ── takeDamage ───────────────────────────────────────────────────────────

    @Test
    void takeDamage_reducesHealthByExactAmount() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR); // HP = 120
        warrior.takeDamage(30);
        assertEquals(90, warrior.getHealth());
    }

    @Test
    void takeDamage_healthNeverDropsBelowZero() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);
        warrior.takeDamage(9999);
        assertEquals(0, warrior.getHealth());
    }

    // ── heal ─────────────────────────────────────────────────────────────────

    @Test
    void heal_restoresHealthByAmount() {
        Hero mage = Hero.createHero("Merlin", HeroType.MAGE); // HP = 80
        mage.takeDamage(30); // HP → 50
        mage.heal(20);
        assertEquals(70, mage.getHealth());
    }

    @Test
    void heal_cannotExceedMaxHealth() {
        Hero mage = Hero.createHero("Merlin", HeroType.MAGE); // maxHP = 80
        mage.takeDamage(5);  // HP → 75
        mage.heal(100);      // would be 175, but must cap at 80
        assertEquals(80, mage.getHealth());
    }

    // ── isAlive ──────────────────────────────────────────────────────────────

    @Test
    void isAlive_trueWhenHealthAboveZero() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);
        assertTrue(warrior.isAlive());
    }

    @Test
    void isAlive_falseWhenHealthReachesZero() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);
        warrior.takeDamage(warrior.getMaxHealth());
        assertFalse(warrior.isAlive());
    }
}
