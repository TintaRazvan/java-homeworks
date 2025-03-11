package utcluj.aut.lab2.exercises;

import java.util.Scanner;

/**
 * Class for calculating factorials using recursive and non-recursive approaches.
 * Students should implement all methods to pass the unit tests.
 */
public class Ex3FactorialCalculator {

    /**
     * Calculates the factorial of n using recursion.
     *
     * @param n the number to calculate factorial for
     * @return the factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    public long recursiveFactorial(int n) {
        // TODO: Implement this method using recursion
        if(n<0){
            throw new ArithmeticException("Invalid input");
        }

        if(n==0){
             return 1;}

        return n*recursiveFactorial(n-1);
    }

    /**
     * Calculates the factorial of n using a non-recursive approach.
     *
     * @param n the number to calculate factorial for
     * @return the factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    public long nonRecursiveFactorial(int n) {
        // TODO: Implement this method using a loop (not recursion)
         if(n<0){
            throw new ArithmeticException("Invalid input");}
       long factorial = 1;
            for(int i=1;i<=n;i++){}
                return factorial;    }

    /**
     * Compares the execution time of both factorial methods.
     *
     * @param n the number to calculate factorial for
     * @return an array with [recursiveTime, nonRecursiveTime] in nanoseconds
     */
    public long[] compareExecutionTime(int n) {
        // TODO: Implement this method
        long startRecursive=System.nanoTime();
        recursiveFactorial(n);
        long endRecursive=System.nanoTime();
        long startNonRecursive=System.nanoTime();
        nonRecursiveFactorial(n);
        long endNonRecursive=System.nanoTime();
        long nonRecursiveTime=endNonRecursive - startNonRecursive;
        return new long[] {recursiveTime, nonRecursiveTime};




    }

     public static void main(String[] args) {
        // TODO: Implement the main method
         Ex3FactorialCalculator calculator = new Ex3FactorialCalculator();
         Scanner scanner = new Scanner(System.in);
         System.out.println("Enter the number of calculations you want to perform");
         int n = scanner.nextInt();
         if(n<0){
             throw new ArithmeticException("Invalid input");

         }
         long recursiveFactorial=calculator.recursiveFactorial(n);
         long nonRecursiveFactorial=calculator.nonRecursiveFactorial(n);
         long[] times = calculator.compareExecutionTime(n);




        // 1. Create an instance of FactorialCalculator
        // 2. Read an integer input from the user
        // 3. Calculate the factorial using both recursive and non-recursive methods
        // 4. Compare the execution times of both methods
        // 5. Print the results (factorials and execution times)
    }
}
