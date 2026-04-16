package com.tournament.battle;

import com.tournament.model.Hero;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TurnManager {

    private final Random random = new Random();

    /**
     * Determines turn order: the hero with higher speed goes first.
     * On equal speed — random order.
     */
    public List<Hero> determineTurnOrder(Hero a, Hero b) {
        List<Hero> order = new ArrayList<>(2);
        if (a.getSpeed() > b.getSpeed()) {
            order.add(a);
            order.add(b);
        } else if (b.getSpeed() > a.getSpeed()) {
            order.add(b);
            order.add(a);
        } else {
            if (random.nextBoolean()) {
                order.add(a);
                order.add(b);
            } else {
                order.add(b);
                order.add(a);
            }
        }
        return order;
    }
}
