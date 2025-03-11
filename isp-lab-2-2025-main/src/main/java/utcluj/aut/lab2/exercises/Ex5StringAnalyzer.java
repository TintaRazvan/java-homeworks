package utcluj.aut.lab2.exercises;

import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public class Ex5StringAnalyzer {

    public String[] parseInput(String input) {
        if (input == null || input.isEmpty()) return new String[0];
        return input.split(";");
    }

    public String[] findLongest(String[] strings) {
        if (strings == null || strings.length == 0) return new String[0];

        int maxLength = Arrays.stream(strings)
                .filter(Objects::nonNull)
                .mapToInt(String::length)
                .max().orElse(0);

        return Arrays.stream(strings)
                .filter(s -> s != null && s.length() == maxLength)
                .toArray(String[]::new);
    }

    public String[] findShortest(String[] strings) {
        if (strings == null || strings.length == 0) return new String[0];

        int minLength = Arrays.stream(strings)
                .filter(Objects::nonNull)
                .mapToInt(String::length)
                .min().orElse(0);

        return Arrays.stream(strings)
                .filter(s -> s != null && s.length() == minLength)
                .toArray(String[]::new);
    }

    public int[] countVowels(String[] strings) {
        if (strings == null) return new int[0];

        int[] vowelCounts = new int[strings.length];
        for (int i = 0; i < strings.length; i++) {
            if (strings[i] != null) {
                vowelCounts[i] = (int) strings[i].toLowerCase().chars()
                        .filter(c -> "aeiou".indexOf(c) != -1)
                        .count();
            }
        }
        return vowelCounts;
    }

    public int[] countConsonants(String[] strings) {
        if (strings == null) return new int[0];

        int[] consonantCounts = new int[strings.length];
        for (int i = 0; i < strings.length; i++) {
            if (strings[i] != null) {
                consonantCounts[i] = (int) strings[i].toLowerCase().chars()
                        .filter(c -> Character.isLetter(c) && "aeiou".indexOf(c) == -1)
                        .count();
            }
        }
        return consonantCounts;
    }

    public String[] findMostVowels(String[] strings) {
        if (strings == null || strings.length == 0) return new String[0];

        int maxVowels = Arrays.stream(strings)
                .filter(Objects::nonNull)
                .mapToInt(s -> (int) s.toLowerCase().chars()
                        .filter(c -> "aeiou".indexOf(c) != -1)
                        .count())
                .max().orElse(0);

        return Arrays.stream(strings)
                .filter(s -> s != null && s.toLowerCase().chars()
                        .filter(c -> "aeiou".indexOf(c) != -1)
                        .count() == maxVowels)
                .toArray(String[]::new);
    }

    public String[] findMostConsonants(String[] strings) {
        if (strings == null || strings.length == 0) return new String[0];

        int maxConsonants = Arrays.stream(strings)
                .filter(Objects::nonNull)
                .mapToInt(s -> (int) s.toLowerCase().chars()
                        .filter(c -> Character.isLetter(c) && "aeiou".indexOf(c) == -1)
                        .count())
                .max().orElse(0);

        return Arrays.stream(strings)
                .filter(s -> s != null && s.toLowerCase().chars()
                        .filter(c -> Character.isLetter(c) && "aeiou".indexOf(c) == -1)
                        .count() == maxConsonants)
                .toArray(String[]::new);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        scanner.close();

        Ex3FactorialCalculator calculator = new Ex3FactorialCalculator();

        long recursiveResult = calculator.recursiveFactorial(n);
        long nonRecursiveResult = calculator.nonRecursiveFactorial(n);
        long[] times = calculator.compareExecutionTime(n);

        System.out.println("Factorial using recursion: " + recursiveResult);
        System.out.println("Factorial using iteration: " + nonRecursiveResult);
        System.out.println("Recursive execution time: " + times[0] + " ns");
        System.out.println("Non-recursive execution time: " + times[1] + " ns");
    }
}
