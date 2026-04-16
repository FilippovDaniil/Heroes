package com.tournament.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Warrior special: CRITICAL HIT — 25% chance, damage x1.5
 *
 * Random injection map (nextInt(100) returns N, roll = N+1):
 *   N=0  → roll=1  → 1 ≤ 25 → CRIT fires
 *   N=25 → roll=26 → 26 > 25 → normal attack
 */
class WarriorTest {

    // Warrior(ATK=25) vs Mage(DEF=5): base damage = max(5, 25-5) = 20
    // Crit damage = (int)(20 * 1.5) = 30

    @Test
    void performSpecialAction_critFires_returnsSpecialResult() throws HeroDeadException {
        Warrior warrior = new Warrior("Attila");
        Mage    target  = new Mage("Merlin");
        HeroTestUtil.injectFixedRandom(warrior, 0); // force roll=1 → crit

        ActionResult result = warrior.attack(target);

        assertTrue(result.isSpecialFired());
        assertEquals(Action.SPECIAL, result.getActionType());
        assertEquals("CRITICAL HIT!", result.getDescription());
    }

    @Test
    void performSpecialAction_critFires_dealsBonusDamage() throws HeroDeadException {
        Warrior warrior = new Warrior("Attila");
        Mage    target  = new Mage("Merlin"); // DEF=5
        HeroTestUtil.injectFixedRandom(warrior, 0); // force crit

        int hpBefore = target.getHealth();
        warrior.attack(target);
        int damageDealt = hpBefore - target.getHealth();

        // base = 25-5 = 20, crit = (int)(20*1.5) = 30
        assertEquals(30, damageDealt);
    }

    @Test
    void performSpecialAction_critMisses_dealsNormalDamage() throws HeroDeadException {
        Warrior warrior = new Warrior("Attila");
        Mage    target  = new Mage("Merlin"); // DEF=5
        HeroTestUtil.injectFixedRandom(warrior, 25); // force roll=26 → no crit

        int hpBefore = target.getHealth();
        ActionResult result = warrior.attack(target);
        int damageDealt = hpBefore - target.getHealth();

        assertFalse(result.isSpecialFired());
        assertEquals(Action.ATTACK, result.getActionType());
        assertEquals(20, damageDealt); // max(5, 25-5) = 20
    }
}
