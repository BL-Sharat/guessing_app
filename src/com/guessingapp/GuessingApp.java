package com.guessingapp;

import java.util.Scanner;

public class GuessingApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean restart;

        System.out.println("Welcome to the Guessing App");

        do {
            System.out.print("Enter Player Name: ");
            String player = scanner.nextLine();

            GameConfig config = new GameConfig();
            config.showRules();

            int attempts = 0;
            int hintsUsed = 0;
            boolean win = false;

            while (attempts < config.getMaxAttempts()) {
                try {
                    System.out.print("Enter your guess: ");
                    int guess = ValidationService.validateInput(scanner.nextLine());

                    attempts++;
                    String result = GuessValidator.validateGuess(guess, config.getTargetNumber());

                    if ("CORRECT".equals(result)) {
                        System.out.println("🎉 Correct! You won.");
                        win = true;
                        break;
                    } else {
                        System.out.println(result.equals("LOW") ? "Too Low" : "Too High");
                        if (hintsUsed < config.getMaxHints()) {
                            hintsUsed++;
                            System.out.println(HintService.generateHint(config.getTargetNumber(), hintsUsed));
                        }
                    }
                } catch (InvalidInputException e) {
                    System.out.println(e.getMessage());
                }
            }

            StorageService.saveResult(player, attempts, win);
            restart = GameController.restartGame(scanner);

        } while (restart);

        scanner.close();
        System.out.println("Thank you for playing!");
    }
}
