package com.tournament.ui;

import java.util.Scanner;

public class ConsoleReader {

    private final Scanner scanner;

    public ConsoleReader() {
        this.scanner = new Scanner(System.in);
    }

    /** Asks for hero count: even number from 2 to 8. */
    public int readHeroCount() {
        while (true) {
            System.out.print("How many heroes? (2, 4, 6, 8): ");
            String input = scanner.nextLine().trim();
            try {
                int count = Integer.parseInt(input);
                if (count >= 2 && count <= 8 && count % 2 == 0) {
                    return count;
                }
                System.out.println("Error: enter an even number between 2 and 8.");
            } catch (NumberFormatException e) {
                System.out.println("Error: enter a whole number.");
            }
        }
    }

    /** Asks for a non-empty hero name. */
    public String readHeroName() {
        while (true) {
            System.out.print("Name: ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("Error: name cannot be empty.");
        }
    }

    /** Asks for hero type: 1, 2, or 3. */
    public int readHeroType() {
        while (true) {
            System.out.print("Type (1-Warrior, 2-Mage, 3-Archer): ");
            String input = scanner.nextLine().trim();
            try {
                int type = Integer.parseInt(input);
                if (type >= 1 && type <= 3) {
                    return type;
                }
                System.out.println("Error: enter 1, 2, or 3.");
            } catch (NumberFormatException e) {
                System.out.println("Error: enter a whole number.");
            }
        }
    }

    public void close() {
        scanner.close();
    }
}
