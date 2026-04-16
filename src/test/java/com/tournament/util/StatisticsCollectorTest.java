package com.tournament.util;

import com.tournament.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StatisticsCollectorTest {

    private StatisticsCollector stats;

    @BeforeEach
    void setUp() {
        stats = new StatisticsCollector();
    }

    // ── Registration ─────────────────────────────────────────────────────────

    @Test
    void registerHero_addsHeroToStatsMap() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);
        stats.registerHero(warrior);

        assertTrue(stats.getStatsMap().containsKey("Attila"));
    }

    @Test
    void registerHero_initialCountersAreAllZero() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);
        stats.registerHero(warrior);

        StatisticsCollector.HeroStats heroStats = stats.getStatsMap().get("Attila");
        assertEquals(0, heroStats.getCriticalHits());
        assertEquals(0, heroStats.getHeals());
        assertEquals(0, heroStats.getPreciseShots());
    }

    // ── Recording specials ───────────────────────────────────────────────────

    @Test
    void recordAction_warriorCrit_incrementsCritCounter() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);
        stats.registerHero(warrior);

        ActionResult crit = new ActionResult(Action.SPECIAL, 30, 0, true, "CRITICAL HIT!");
        stats.recordAction(warrior, crit);
        stats.recordAction(warrior, crit);

        assertEquals(2, stats.getStatsMap().get("Attila").getCriticalHits());
    }

    @Test
    void recordAction_mageHeal_incrementsHealCounter() {
        Hero mage = Hero.createHero("Merlin", HeroType.MAGE);
        stats.registerHero(mage);

        ActionResult heal = new ActionResult(Action.SPECIAL, 0, 20, true, "HEALING!");
        stats.recordAction(mage, heal);

        assertEquals(1, stats.getStatsMap().get("Merlin").getHeals());
    }

    @Test
    void recordAction_archerPreciseShot_incrementsShotCounter() {
        Hero archer = Hero.createHero("Legolas", HeroType.ARCHER);
        stats.registerHero(archer);

        ActionResult shot = new ActionResult(Action.SPECIAL, 20, 0, true, "PRECISE SHOT!");
        stats.recordAction(archer, shot);

        assertEquals(1, stats.getStatsMap().get("Legolas").getPreciseShots());
    }

    @Test
    void recordAction_normalAttack_doesNotIncrementAnyCounter() {
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);
        stats.registerHero(warrior);

        ActionResult normal = new ActionResult(Action.ATTACK, 20, 0, false, "Normal attack");
        stats.recordAction(warrior, normal);

        StatisticsCollector.HeroStats heroStats = stats.getStatsMap().get("Attila");
        assertEquals(0, heroStats.getCriticalHits());
        assertEquals(0, heroStats.getHeals());
        assertEquals(0, heroStats.getPreciseShots());
    }

    @Test
    void recordAction_unregisteredHero_doesNotThrow() {
        // A hero that was never registered should be silently ignored
        Hero unknown = Hero.createHero("Ghost", HeroType.WARRIOR);
        ActionResult crit = new ActionResult(Action.SPECIAL, 30, 0, true, "CRITICAL HIT!");

        assertDoesNotThrow(() -> stats.recordAction(unknown, crit));
    }
}
