package isp.lab6.exercise1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Exercise1 {
    public static void main(String[] args) {
        StudentManagement sm = new StudentManagement();
        Scanner sc = new Scanner(System.in);
        boolean flag = true;

        while (flag) {
            System.out.println("\n===== Student Grade Management System =====");
            System.out.println("1. Add a student");
            System.out.println("2. Add grades to a student");
            System.out.println("3. Remove a student");
            System.out.println("4. Update student information");
            System.out.println("5. Calculate average grade of a student");
            System.out.println("6. Display all students");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:

            }
        }
    }
}
