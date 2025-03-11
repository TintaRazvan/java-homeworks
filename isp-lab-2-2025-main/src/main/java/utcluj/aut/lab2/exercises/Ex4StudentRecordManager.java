package utcluj.aut.lab2.exercises;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * Application that manages student records using only Strings and arrays.
 * The program allows users to input student records, filter them by grade,
 * and sort them by different criteria.
 */
public class Ex4StudentRecordManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String[]> records = new ArrayList<>();

        System.out.println("Enter student records (name,age,grade). Type 'done' to finish:");
        while (true) {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("done")) break;
            String[] record = parseStudentRecord(input);
            if (record != null) {
                records.add(record);
            } else {
                System.out.println("Invalid format. Try again.");
            }
        }

        String[] options = getFilterAndSortOptions();
        String[][] filtered = filterByGrade(records.toArray(new String[0][]), options[0]);
        String[][] sorted = sortRecords(filtered, options[1], Boolean.parseBoolean(options[2]));

        displayRecords(sorted);
    }

    public static String[] parseStudentRecord(String record) {
        if (record == null || record.isEmpty()) {
            return null;
        }
        String[] parts = record.split(",");
        if (parts.length != 3) { // ✅ Corectat
            return null;
        }
        if (!isInteger(parts[1].trim()) || !isInteger(parts[2].trim())) {
            return null;
        }
        return new String[]{parts[0].trim(), parts[1].trim(), parts[2].trim()};
    }

    public static String[][] filterByGrade(String[][] records, String minGrade) {
        if (!isInteger(minGrade)) {
            return new String[0][];
        }
        int min = Integer.parseInt(minGrade);
        int count = 0;

        for (String[] record : records) {
            if (Integer.parseInt(record[2]) >= min) {
                count++;
            }
        }

        String[][] filtered = new String[count][];
        int index = 0;
        for (String[] record : records) {
            if (Integer.parseInt(record[2]) >= min) {
                filtered[index++] = record;
            }
        }

        return filtered;
    }

    public static String[][] sortRecords(String[][] records, String sortBy, boolean ascending) {
        if (records == null || records.length == 0) return records;

        String[][] sorted = records.clone(); // ✅ Corectat

        int index = switch (sortBy.toLowerCase()) {
            case "name" -> 0;
            case "age" -> 1;
            case "grade" -> 2;
            default -> -1;
        };

        if (index == -1) return sorted;

        Arrays.sort(sorted, (a, b) -> {
            int result;
            if (index == 0) {
                result = a[index].compareTo(b[index]);
            } else {
                result = Integer.parseInt(a[index]) - Integer.parseInt(b[index]);
            }
            return ascending ? result : -result;
        });

        return sorted;
    }

    public static void displayRecords(String[][] records) {
        if (records == null || records.length == 0) {
            System.out.println("No records to display.");
            return;
        }
        System.out.printf("%-20s %-5s %-5s\n", "Name", "Age", "Grade");
        System.out.println("-------------------------------");
        for (String[] record : records) {
            System.out.printf("%-20s %-5s %-5s\n", record[0], record[1], record[2]);
        }
    }

    public static String[] getFilterAndSortOptions() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter minimum grade: ");
        String minGrade = scanner.nextLine().trim();
        System.out.print("Sort by (name, age, grade): ");
        String sortBy = scanner.nextLine().trim();
        System.out.print("Sort ascending? (true/false): ");
        String ascending = scanner.nextLine().trim();

        return new String[]{minGrade, sortBy, ascending};
    }

    public static boolean isInteger(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
