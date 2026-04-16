package com.tournament.tournament;

import com.tournament.model.Hero;
import com.tournament.model.HeroType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BracketBuilderTest {

    private final BracketBuilder builder = new BracketBuilder();

    private Hero hero(String name) {
        return Hero.createHero(name, HeroType.WARRIOR);
    }

    // ── buildBracket ─────────────────────────────────────────────────────────

    @Test
    void buildBracket_twoHeroes_onePair() {
        List<Hero> heroes = List.of(hero("A"), hero("B"));

        List<Hero[]> pairs = builder.buildBracket(heroes);

        assertEquals(1, pairs.size());
        assertEquals("A", pairs.get(0)[0].getName());
        assertEquals("B", pairs.get(0)[1].getName());
    }

    @Test
    void buildBracket_fourHeroes_firstVsLast_secondVsThird() {
        List<Hero> heroes = List.of(hero("A"), hero("B"), hero("C"), hero("D"));

        List<Hero[]> pairs = builder.buildBracket(heroes);

        assertEquals(2, pairs.size());
        // Pair 1: index 0 vs index 3
        assertEquals("A", pairs.get(0)[0].getName());
        assertEquals("D", pairs.get(0)[1].getName());
        // Pair 2: index 1 vs index 2
        assertEquals("B", pairs.get(1)[0].getName());
        assertEquals("C", pairs.get(1)[1].getName());
    }

    @Test
    void buildBracket_eightHeroes_fourPairs() {
        List<Hero> heroes = List.of(
                hero("1"), hero("2"), hero("3"), hero("4"),
                hero("5"), hero("6"), hero("7"), hero("8"));

        List<Hero[]> pairs = builder.buildBracket(heroes);

        assertEquals(4, pairs.size());
    }

    // ── buildNextRound ───────────────────────────────────────────────────────

    @Test
    void buildNextRound_evenWinners_correctPairs() {
        List<Hero> winners = List.of(hero("W1"), hero("W2"), hero("W3"), hero("W4"));

        List<Hero[]> pairs = builder.buildNextRound(winners);

        assertEquals(2, pairs.size());
        assertEquals("W1", pairs.get(0)[0].getName());
        assertEquals("W2", pairs.get(0)[1].getName());
        assertEquals("W3", pairs.get(1)[0].getName());
        assertEquals("W4", pairs.get(1)[1].getName());
    }

    @Test
    void buildNextRound_oddWinners_lastOneGetsNoPair() {
        List<Hero> winners = List.of(hero("W1"), hero("W2"), hero("W3")); // 3 winners

        List<Hero[]> pairs = builder.buildNextRound(winners);

        assertEquals(1, pairs.size()); // only W1 vs W2, W3 is the bye hero
    }

    // ── getByeHero ───────────────────────────────────────────────────────────

    @Test
    void getByeHero_oddWinners_returnsLastHero() {
        Hero last = hero("Last");
        List<Hero> winners = List.of(hero("W1"), hero("W2"), last);

        Hero bye = builder.getByeHero(winners);

        assertSame(last, bye);
    }

    @Test
    void getByeHero_evenWinners_returnsNull() {
        List<Hero> winners = List.of(hero("W1"), hero("W2"));

        assertNull(builder.getByeHero(winners));
    }
}
