package com.tournament.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Archer special: PRECISE SHOT — 20% chance, ignores target's defense (damage = attack).
 *
 * Random injection map:
 *   N=0  → roll=1  → 1 ≤ 20 → PRECISE SHOT fires
 *   N=20 → roll=21 → 21 > 20 → normal attack
 */
class ArcherTest {

    @Test
    void performSpecialAction_preciseShotFires_returnsSpecialResult() throws HeroDeadException {
        Archer  archer = new Archer("Legolas");
        Warrior target = new Warrior("Attila");
        HeroTestUtil.injectFixedRandom(archer, 0); // force precise shot

        ActionResult result = archer.attack(target);

        assertTrue(result.isSpecialFired());
        assertEquals(Action.SPECIAL, result.getActionType());
        assertEquals("PRECISE SHOT!", result.getDescription());
    }

    @Test
    void performSpecialAction_preciseShotFires_ignoresDefense() throws HeroDeadException {
        Archer  archer = new Archer("Legolas");  // ATK = 20
        Warrior target = new Warrior("Attila");   // DEF = 10
        HeroTestUtil.injectFixedRandom(archer, 0);

        int hpBefore   = target.getHealth();
        archer.attack(target);
        int damageDealt = hpBefore - target.getHealth();

        // Precise shot: damage = attack (20), defense is ignored
        assertEquals(20, damageDealt);
    }

    @Test
    void performSpecialAction_normalAttack_subtractsDefense() throws HeroDeadException {
        Archer  archer = new Archer("Legolas");   // ATK = 20
        Warrior target = new Warrior("Attila");    // DEF = 10
        HeroTestUtil.injectFixedRandom(archer, 20); // force normal attack

        int hpBefore   = target.getHealth();
        ActionResult result = archer.attack(target);
        int damageDealt = hpBefore - target.getHealth();

        assertFalse(result.isSpecialFired());
        assertEquals(10, damageDealt); // max(5, 20-10) = 10
    }

    @Test
    void preciseShotDamage_higherThanNormalAttack_whenDefenseIsHigh() throws HeroDeadException {
        // Verifies that precise shot (ignores defense) deals more than normal attack
        Archer  archer      = new Archer("Legolas");  // ATK=20
        Warrior normalTarget = new Warrior("Target1"); // DEF=10
        Warrior preciseTarget = new Warrior("Target2");

        HeroTestUtil.injectFixedRandom(archer, 20); // normal attack
        int hpBefore = normalTarget.getHealth();
        archer.attack(normalTarget);
        int normalDamage = hpBefore - normalTarget.getHealth(); // max(5, 20-10) = 10

        HeroTestUtil.injectFixedRandom(archer, 0); // precise shot
        hpBefore = preciseTarget.getHealth();
        archer.attack(preciseTarget);
        int preciseDamage = hpBefore - preciseTarget.getHealth(); // 20

        assertTrue(preciseDamage > normalDamage);
    }
}
