package com.tournament.model;

import java.lang.reflect.Field;
import java.util.Random;

/**
 * Helper that injects a fixed Random into a Hero via reflection.
 * This lets tests control the random outcome without changing production code.
 *
 * How it works:
 *   injectFixedRandom(hero, 0)  → nextInt(100) always returns 0  → roll = 1 → special fires
 *   injectFixedRandom(hero, 25) → nextInt(100) always returns 25 → roll = 26 → special misses (for Warrior)
 */
class HeroTestUtil {

    static void injectFixedRandom(Hero hero, int returnValue) {
        try {
            Field field = Hero.class.getDeclaredField("random");
            field.setAccessible(true);
            field.set(hero, new Random() {
                @Override
                public int nextInt(int bound) {
                    return returnValue;
                }
            });
        } catch (Exception e) {
            throw new RuntimeException("Could not inject Random into Hero", e);
        }
    }
}
