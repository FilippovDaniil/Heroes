package com.tournament.tournament;

import com.tournament.model.Hero;

import java.util.ArrayList;
import java.util.List;

public class BracketBuilder {

    /**
     * Builds the initial bracket: first vs last, second vs second-to-last, etc.
     */
    public List<Hero[]> buildBracket(List<Hero> heroes) {
        List<Hero[]> pairs = new ArrayList<>();
        int size = heroes.size();
        for (int i = 0; i < size / 2; i++) {
            pairs.add(new Hero[]{heroes.get(i), heroes.get(size - 1 - i)});
        }
        return pairs;
    }

    /**
     * Builds pairs for the next round from the list of winners.
     * If the number of winners is odd, the last winner gets a bye.
     */
    public List<Hero[]> buildNextRound(List<Hero> winners) {
        List<Hero[]> pairs = new ArrayList<>();
        for (int i = 0; i + 1 < winners.size(); i += 2) {
            pairs.add(new Hero[]{winners.get(i), winners.get(i + 1)});
        }
        return pairs;
    }

    /** Returns the bye hero if the number of winners is odd, otherwise null. */
    public Hero getByeHero(List<Hero> winners) {
        if (winners.size() % 2 != 0) {
            return winners.get(winners.size() - 1);
        }
        return null;
    }
}
