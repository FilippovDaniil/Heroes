package com.tournament.battle;

import com.tournament.model.Hero;
import com.tournament.model.HeroType;
import com.tournament.util.StatisticsCollector;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class BattleTest {

    // Suppress console output during battle tests
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void suppressOutput() {
        System.setOut(new PrintStream(new ByteArrayOutputStream()));
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    private Battle newBattle() {
        StatisticsCollector stats = new StatisticsCollector();
        return new Battle(stats);
    }

    // ── Core correctness ─────────────────────────────────────────────────────

    @Test
    void conduct_alwaysReturnsAWinner() {
        Hero winner = newBattle().conduct(
                Hero.createHero("Attila",  HeroType.WARRIOR),
                Hero.createHero("Merlin",  HeroType.MAGE));

        assertNotNull(winner);
    }

    @Test
    void conduct_winnerIsAlive() {
        Hero hero1 = Hero.createHero("Attila", HeroType.WARRIOR);
        Hero hero2 = Hero.createHero("Merlin", HeroType.MAGE);

        Hero winner = newBattle().conduct(hero1, hero2);

        assertTrue(winner.isAlive());
    }

    @Test
    void conduct_loserHasZeroHealth() {
        Hero hero1 = Hero.createHero("Attila", HeroType.WARRIOR);
        Hero hero2 = Hero.createHero("Merlin", HeroType.MAGE);

        Hero winner = newBattle().conduct(hero1, hero2);
        Hero loser  = (winner == hero1) ? hero2 : hero1;

        assertEquals(0, loser.getHealth());
        assertFalse(loser.isAlive());
    }

    @Test
    void conduct_winnerIsOneOfTheTwoParticipants() {
        Hero hero1 = Hero.createHero("Attila",  HeroType.WARRIOR);
        Hero hero2 = Hero.createHero("Legolas", HeroType.ARCHER);

        Hero winner = newBattle().conduct(hero1, hero2);

        assertTrue(winner == hero1 || winner == hero2);
    }

    // ── Liskov Substitution Principle ────────────────────────────────────────

    @Test
    void lsp_replacingWarriorWithArcherDoesNotBreakBattle() {
        // LSP: Archer can substitute for Warrior in Battle without breaking anything
        Hero hero1 = new com.tournament.model.Archer("Legolas");  // Archer instead of Warrior
        Hero hero2 = new com.tournament.model.Mage("Merlin");

        Hero winner = newBattle().conduct(hero1, hero2);

        assertNotNull(winner);
        assertTrue(winner.isAlive());
        assertTrue(winner == hero1 || winner == hero2);
    }

    @Test
    void lsp_allThreeTypesCanFightEachOther() {
        // All 6 combinations of hero types must produce a valid result
        HeroType[] types = HeroType.values();
        for (HeroType t1 : types) {
            for (HeroType t2 : types) {
                Hero a = Hero.createHero("A", t1);
                Hero b = Hero.createHero("B", t2);
                Hero winner = newBattle().conduct(a, b);
                assertTrue(winner.isAlive(),
                        "Battle between " + t1 + " and " + t2 + " produced a dead winner");
            }
        }
    }
}
