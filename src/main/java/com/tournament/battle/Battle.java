package com.tournament.battle;

import com.tournament.model.ActionResult;
import com.tournament.model.Hero;
import com.tournament.model.HeroDeadException;
import com.tournament.util.StatisticsCollector;

import java.util.List;

public class Battle {

    private static final int MAX_TURNS = 500;

    private final StatisticsCollector statisticsCollector;

    public Battle(StatisticsCollector statisticsCollector) {
        this.statisticsCollector = statisticsCollector;
    }

    /**
     * Conducts a single fight between two heroes.
     * Returns the winner.
     * Depends on the Hero abstraction, not on concrete classes (DIP).
     */
    public Hero conduct(Hero hero1, Hero hero2) {
        System.out.println("\n=== Fight: "
                + hero1.getType().getDisplayName() + " " + hero1.getName()
                + " vs "
                + hero2.getType().getDisplayName() + " " + hero2.getName() + " ===");

        TurnManager turnManager = new TurnManager();
        List<Hero> order = turnManager.determineTurnOrder(hero1, hero2);
        Hero first  = order.get(0);
        Hero second = order.get(1);

        int turnNumber = 1;

        while (first.isAlive() && second.isAlive() && turnNumber <= MAX_TURNS) {
            // First hero's turn
            try {
                performTurn(first, second, turnNumber++);
            } catch (HeroDeadException e) {
                System.out.println("[!] " + e.getMessage());
                break;
            }

            if (!second.isAlive()) break;

            // Second hero's turn
            try {
                performTurn(second, first, turnNumber++);
            } catch (HeroDeadException e) {
                System.out.println("[!] " + e.getMessage());
                break;
            }
        }

        Hero winner = first.isAlive() ? first : second;
        System.out.println("Winner: " + winner.getName() + " (HP: " + winner.getHealth() + ")");
        return winner;
    }

    private void performTurn(Hero attacker, Hero defender, int turnNumber) throws HeroDeadException {
        if (!attacker.isAlive()) {
            throw new HeroDeadException(attacker);
        }

        int attackerHpBefore = attacker.getHealth();
        int defenderHpBefore = defender.getHealth();

        ActionResult result = attacker.attack(defender);
        statisticsCollector.recordAction(attacker, result);

        int attackerHpAfter = attacker.getHealth();
        int defenderHpAfter = defender.getHealth();

        printTurn(turnNumber, attacker, defender, result,
                attackerHpBefore, attackerHpAfter,
                defenderHpBefore, defenderHpAfter);
    }

    private void printTurn(int turnNumber, Hero attacker, Hero defender,
                            ActionResult result,
                            int attackerHpBefore, int attackerHpAfter,
                            int defenderHpBefore, int defenderHpAfter) {
        StringBuilder sb = new StringBuilder();
        sb.append("Turn ").append(turnNumber)
          .append(" (").append(attacker.getName()).append("): ")
          .append(result.getDescription()).append(". ");

        if (result.getHealingDone() > 0) {
            sb.append("+").append(result.getHealingDone()).append(" HP. ")
              .append(attacker.getName()).append(" HP: ")
              .append(attackerHpBefore).append(" -> ").append(attackerHpAfter);
        } else {
            sb.append("Damage ").append(result.getDamageDealt()).append(". ")
              .append(defender.getName()).append(" HP: ")
              .append(defenderHpBefore).append(" -> ").append(defenderHpAfter);
        }

        System.out.println(sb);
    }
}
