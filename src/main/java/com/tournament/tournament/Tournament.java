package com.tournament.tournament;

import com.tournament.battle.Battle;
import com.tournament.model.Hero;
import com.tournament.util.StatisticsCollector;

import java.util.ArrayList;
import java.util.List;

public class Tournament {

    private final List<Hero> heroes;
    private final StatisticsCollector statisticsCollector;
    private final BracketBuilder bracketBuilder;
    private final Battle battle;

    public Tournament(List<Hero> heroes, StatisticsCollector statisticsCollector) {
        this.heroes              = new ArrayList<>(heroes);
        this.statisticsCollector = statisticsCollector;
        this.bracketBuilder      = new BracketBuilder();
        this.battle              = new Battle(statisticsCollector);

        for (Hero hero : heroes) {
            statisticsCollector.registerHero(hero);
        }
    }

    public void run() {
        printInitialBracket();

        List<Hero> currentRound = new ArrayList<>(heroes);
        int roundNumber = 1;

        while (currentRound.size() > 1) {
            List<Hero[]> pairs = (roundNumber == 1)
                    ? bracketBuilder.buildBracket(currentRound)
                    : bracketBuilder.buildNextRound(currentRound);

            if (currentRound.size() > 2) {
                System.out.println("\n=== ROUND " + roundNumber + " ===");
            } else {
                System.out.println("\n=== FINAL ===");
            }

            List<Hero> winners = new ArrayList<>();

            for (Hero[] pair : pairs) {
                Hero winner = battle.conduct(pair[0], pair[1]);
                winners.add(winner);
            }

            Hero byeHero = bracketBuilder.getByeHero(currentRound);
            if (byeHero != null) {
                System.out.println("\n" + byeHero.getType().getDisplayName()
                        + " " + byeHero.getName() + " advances to the next round (bye).");
                winners.add(byeHero);
            }

            currentRound = winners;
            roundNumber++;
        }

        Hero champion = currentRound.get(0);
        System.out.println("\n*** TOURNAMENT WINNER: "
                + champion.getType().getDisplayName() + " "
                + champion.getName() + " ***");

        statisticsCollector.printStatistics();
    }

    private void printInitialBracket() {
        System.out.println("\n--- Tournament bracket ---");
        List<Hero[]> initialPairs = bracketBuilder.buildBracket(heroes);
        for (int i = 0; i < initialPairs.size(); i++) {
            Hero[] pair = initialPairs.get(i);
            System.out.println("Fight " + (i + 1) + ": " + pair[0].getName() + " vs " + pair[1].getName());
        }
    }
}
