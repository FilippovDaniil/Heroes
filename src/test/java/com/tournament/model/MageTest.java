package com.tournament.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Mage special: HEALING — 30% chance, restores 20 HP (capped at maxHealth).
 *
 * Random injection map:
 *   N=0  → roll=1  → 1 ≤ 30 → HEAL fires
 *   N=30 → roll=31 → 31 > 30 → normal attack
 */
class MageTest {

    @Test
    void performSpecialAction_healFires_returnsSelfHeal() throws HeroDeadException {
        Mage    mage   = new Mage("Merlin");
        Warrior target = new Warrior("Attila");
        mage.takeDamage(30); // HP: 80 → 50
        HeroTestUtil.injectFixedRandom(mage, 0); // force heal

        ActionResult result = mage.attack(target);

        assertTrue(result.isSpecialFired());
        assertEquals(Action.SPECIAL, result.getActionType());
        assertEquals("HEALING!", result.getDescription());
        assertEquals(20, result.getHealingDone());
        assertEquals(70, mage.getHealth());  // 50 + 20
    }

    @Test
    void performSpecialAction_healFires_doesNotDamageTarget() throws HeroDeadException {
        Mage    mage   = new Mage("Merlin");
        Warrior target = new Warrior("Attila");
        mage.takeDamage(30);
        HeroTestUtil.injectFixedRandom(mage, 0); // force heal

        int targetHpBefore = target.getHealth();
        mage.attack(target);

        assertEquals(targetHpBefore, target.getHealth()); // target untouched
    }

    @Test
    void performSpecialAction_healFires_cappedAtMaxHealth() throws HeroDeadException {
        Mage    mage   = new Mage("Merlin"); // maxHP = 80
        Warrior target = new Warrior("Attila");
        mage.takeDamage(10); // HP: 80 → 70
        HeroTestUtil.injectFixedRandom(mage, 0); // force heal (+20 would reach 90, capped to 80)

        ActionResult result = mage.attack(target);

        assertEquals(10, result.getHealingDone()); // actual heal is only 10
        assertEquals(80, mage.getHealth());         // capped at maxHealth
    }

    @Test
    void performSpecialAction_healMisses_dealsNormalDamage() throws HeroDeadException {
        Mage    mage   = new Mage("Merlin");   // ATK=35
        Warrior target = new Warrior("Attila"); // DEF=10
        HeroTestUtil.injectFixedRandom(mage, 30); // force roll=31 → no heal

        int hpBefore = target.getHealth();
        ActionResult result = mage.attack(target);
        int damageDealt = hpBefore - target.getHealth();

        assertFalse(result.isSpecialFired());
        assertEquals(25, damageDealt); // max(5, 35-10) = 25
    }
}
