package utcluj.aut.lab2.exercises;

import java.util.Random;
import java.util.HashSet;
import java.util.Set;
import java.util.Scanner;

/**
 * Class implementing the Bulls and Cows number guessing game.
 * Students should implement all methods to pass the unit tests.
 */
public class Ex6BullsAndCowsGame {
    private String secretNumber;

    /**
     * Creates a new game with a random secret number.
     */
    public Ex6BullsAndCowsGame() {
        this.secretNumber = generateSecretNumber();
    }

    /**
     * Creates a new game with the specified secret number (for testing).
     *
     * @param secretNumber the secret number to use
     */
    public Ex6BullsAndCowsGame(String secretNumber) {
        this.secretNumber = secretNumber;
    }

    /**
     * Generates a random 4-digit number with no repeated digits.
     *
     * @return a string representing the 4-digit number
     */
    public static String generateSecretNumber() {
        Random random = new Random();
        Set<Integer> digits = new HashSet<>();

        while (digits.size() < 4) {
            int digit = random.nextInt(10);
            digits.add(digit);
        }

        StringBuilder secret = new StringBuilder();
        for (int digit : digits) {
            secret.append(digit);
        }

        return secret.toString();
    }

    /**
     * Evaluates a guess against the secret number.
     *
     * @param guess the guess to evaluate
     * @return an array with [bulls, cows]
     * @throws IllegalArgumentException if the guess is invalid
     */
    public int[] evaluateGuess(String guess) {
        if (guess.length() != 4 || !guess.matches("\\d{4}") || hasDuplicateDigits(guess)) {
            throw new IllegalArgumentException("Invalid guess: must be a 4-digit number with no repeated digits.");
        }

        int bulls = 0;
        int cows = 0;

        for (int i = 0; i < 4; i++) {
            if (guess.charAt(i) == secretNumber.charAt(i)) {
                bulls++;
            } else if (secretNumber.contains(String.valueOf(guess.charAt(i)))) {
                cows++;
            }
        }

        return new int[]{bulls, cows};
    }

    /**
     * Helper method to check for duplicate digits in a string.
     *
     * @param guess the guess string
     * @return true if duplicates exist, false otherwise
     */
    private boolean hasDuplicateDigits(String guess) {
        Set<Character> set = new HashSet<>();
        for (char c : guess.toCharArray()) {
            if (!set.add(c)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Plays the game with a predetermined list of guesses (for testing).
     *
     * @param guesses the list of guesses to try
     * @return the number of attempts needed to guess correctly
     */
    public int playTestGame(String[] guesses) {
        if (guesses == null || guesses.length == 0) {
            throw new IllegalArgumentException("No guesses provided.");
        }

        int attempts = 0;

        for (String guess : guesses) {
            attempts++;
            int[] result = evaluateGuess(guess);
            if (result[0] == 4) {
                return attempts;
            }
        }

        return attempts;
    }


    public void play() {
        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        boolean guessed = false;

        System.out.println("Welcome to Bulls and Cows!");
        System.out.println("Try to guess the 4-digit number with no repeated digits.");

        while (!guessed) {
            System.out.print("Enter your guess: ");
            String guess = scanner.nextLine();

            try {
                int[] result = evaluateGuess(guess);
                attempts++;
                System.out.printf("Bulls: %d, Cows: %d%n", result[0], result[1]);

                if (result[0] == 4) {
                    guessed = true;
                    System.out.printf("Congratulations! You guessed the number in %d attempts.%n", attempts);
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }


    public static void main(String[] args) {
        Ex6BullsAndCowsGame game = new Ex6BullsAndCowsGame();
        game.play();
    }
}
