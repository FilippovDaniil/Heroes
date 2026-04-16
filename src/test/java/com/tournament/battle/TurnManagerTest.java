package com.tournament.battle;

import com.tournament.model.Hero;
import com.tournament.model.HeroType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TurnManagerTest {

    private final TurnManager turnManager = new TurnManager();

    @Test
    void determineTurnOrder_fasterHeroGoesFirst() {
        // Archer (SPD=60) vs Warrior (SPD=50)
        Hero archer  = Hero.createHero("Legolas", HeroType.ARCHER);
        Hero warrior = Hero.createHero("Attila",  HeroType.WARRIOR);

        List<Hero> order = turnManager.determineTurnOrder(archer, warrior);

        assertSame(archer,  order.get(0)); // faster goes first
        assertSame(warrior, order.get(1));
    }

    @Test
    void determineTurnOrder_slowerHeroGoesSecond() {
        // Mage (SPD=40) vs Warrior (SPD=50)
        Hero mage    = Hero.createHero("Merlin", HeroType.MAGE);
        Hero warrior = Hero.createHero("Attila", HeroType.WARRIOR);

        List<Hero> order = turnManager.determineTurnOrder(mage, warrior);

        assertSame(warrior, order.get(0)); // warrior is faster
        assertSame(mage,    order.get(1));
    }

    @Test
    void determineTurnOrder_equalSpeed_returnsBothHeroesInSomeOrder() {
        // Two Warriors (SPD=50 each)
        Hero w1 = Hero.createHero("Attila", HeroType.WARRIOR);
        Hero w2 = Hero.createHero("Gimli",  HeroType.WARRIOR);

        List<Hero> order = turnManager.determineTurnOrder(w1, w2);

        assertEquals(2, order.size());
        assertTrue(order.contains(w1));
        assertTrue(order.contains(w2));
    }
}
