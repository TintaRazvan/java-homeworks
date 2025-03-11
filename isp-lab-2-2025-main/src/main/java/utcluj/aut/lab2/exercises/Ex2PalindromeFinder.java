package utcluj.aut.lab2.exercises;

import java.util.Scanner;

/**
 * Class for finding palindromic numbers in a given range.
 * Students should implement all methods to pass the unit tests.
 */
public class Ex2PalindromeFinder {

    /**
     * Checks if a number is palindromic (reads the same backward as forward).
     *
     * @param number the number to check
     * @return true if the number is palindromic, false otherwise
     */
    public boolean isPalindromic(int number) {
        String string =number+"";
        String reverseString = new StringBuilder(string).reverse().toString();
        return string.equals(reverseString);


    }

    /**
     * Finds all palindromic numbers in the given range [a, b], inclusive.
     *
     * @param a the lower bound of the range
     * @param b the upper bound of the range
     * @return an array of all palindromic numbers in the range
     * @throws IllegalArgumentException if a > b
     */
    public int[] findPalindromes(int a, int b) {
        int[] PalindromCandidates=new int[b-a+1];
        int count = 0;
        for(int i=a;i<=b;i++){
            if(isPalindromic(i)){
                PalindromCandidates[count++]=i;
            }
        }
        int[] Palindromes=new int[count];
        for(int i=0;i<count;i++){
            Palindromes[i]=PalindromCandidates[i];
        }
        return Palindromes;
    }
    private int[] readInterval(){
        Scanner scanner = new Scanner(System.in);
        int a,b;
        boolean isAlessThanB=false;
        do{
            System.out.println("Enter a: ");
            a=scanner.nextInt();
            scanner.nextLine();
            System.out.println("Enter b: ");
            b=scanner.nextInt();
            scanner.nextLine();
            if(a<b){
                isAlessThanB=true;
            }else System.out.println("Invalid input");
        }while(isAlessThanB);
        return new int[]{a,b};

    }

    public static void main(String[] args) {
        Ex2PalindromeFinder finder=new Ex2PalindromeFinder();
        int[] interval=finder.readInterval();
        int[] palindromes=finder.findPalindromes(interval[0],interval[1]);
        System.out.printf("There are %d palindromes\n", palindromes.length);
        System.out.printf("There are %d intervals\n", interval.length);
    }
}
