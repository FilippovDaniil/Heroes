package com.tournament.util;

import com.tournament.model.ActionResult;
import com.tournament.model.Hero;

import java.util.LinkedHashMap;
import java.util.Map;

public class StatisticsCollector {

    public static class HeroStats {
        private final String heroName;
        private int criticalHits;
        private int heals;
        private int preciseShots;

        public HeroStats(Hero hero) {
            this.heroName = hero.getName();
        }

        public void incrementCriticalHits() { criticalHits++; }
        public void incrementHeals()        { heals++; }
        public void incrementPreciseShots() { preciseShots++; }

        public String getHeroName()  { return heroName; }
        public int getCriticalHits() { return criticalHits; }
        public int getHeals()        { return heals; }
        public int getPreciseShots() { return preciseShots; }

        @Override
        public String toString() {
            return heroName + ": crits " + criticalHits
                    + ", heals " + heals
                    + ", precise shots " + preciseShots;
        }
    }

    private final Map<String, HeroStats> statsMap = new LinkedHashMap<>();

    public void registerHero(Hero hero) {
        statsMap.put(hero.getName(), new HeroStats(hero));
    }

    public void recordAction(Hero hero, ActionResult result) {
        if (!result.isSpecialFired()) return;
        HeroStats stats = statsMap.get(hero.getName());
        if (stats == null) return;

        switch (hero.getType()) {
            case WARRIOR -> stats.incrementCriticalHits();
            case MAGE    -> stats.incrementHeals();
            case ARCHER  -> stats.incrementPreciseShots();
        }
    }

    public void printStatistics() {
        System.out.println("\nTournament statistics:");
        statsMap.values().forEach(System.out::println);
    }

    public Map<String, HeroStats> getStatsMap() {
        return statsMap;
    }
}
