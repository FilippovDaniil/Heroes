package com.tournament.ui;

import com.tournament.model.Hero;
import com.tournament.model.HeroType;
import com.tournament.tournament.Tournament;
import com.tournament.util.StatisticsCollector;

import java.util.ArrayList;
import java.util.List;

public class Game {

    private final ConsoleReader consoleReader;

    public Game() {
        this.consoleReader = new ConsoleReader();
    }

    public void start() {
        System.out.println("Welcome to the \"Battle of Heroes\" Tournament!\n");

        int heroCount = consoleReader.readHeroCount();
        List<Hero> heroes = createHeroes(heroCount);

        StatisticsCollector statisticsCollector = new StatisticsCollector();
        Tournament tournament = new Tournament(heroes, statisticsCollector);
        tournament.run();

        consoleReader.close();
    }

    private List<Hero> createHeroes(int count) {
        List<Hero> heroes = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            System.out.println("\nHero #" + i + ":");
            String name    = consoleReader.readHeroName();
            int typeChoice = consoleReader.readHeroType();

            HeroType heroType = switch (typeChoice) {
                case 1  -> HeroType.WARRIOR;
                case 2  -> HeroType.MAGE;
                case 3  -> HeroType.ARCHER;
                default -> throw new IllegalStateException("Unknown type: " + typeChoice);
            };

            Hero hero = Hero.createHero(name, heroType);
            heroes.add(hero);
            System.out.println("Created: " + hero);
        }
        return heroes;
    }
}
