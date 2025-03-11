package utcluj.aut.lab2.exercises;
/**
 * Class for generating and analyzing arrays of random integers.
 * Students should implement all methods to pass the unit tests.
 */
public class Ex1ArrayAnalyzer {

    /**
     * Generates an array of random size between 25 and 150,
     * filled with random integers between -100 and 100.
     *
     * @return an array of random integers
     */
    public int[] generateArray() {
        // TODO: Implement this method
        int min = 25;
        int max = 150;
        int rangeRandom = min + (int)(Math.random() * ((max - min) + 1));
        int[] array = new int[rangeRandom];
        for (int i = 0; i < array.length; i++) {
            array[i] = -100 + (int)(Math.random() * (201));
        }
       return array;

    }

    /**
     * Calculates the average value of all elements in the given array.
     *
     * @param array the array to analyze
     * @return the average value of all elements
     */
    public double calculateAverage(int[] array) {
        // TODO: Implement this method
        if( array.length==0 ) return 0;
        int sum=0;
        for(int i=0;i<array.length;i++) sum+=array[i];
        return (double) sum/ array.length;


    }

    /**
     * Counts how many elements are above and below the given average.
     *
     * @param array the array to analyze
     * @param average the average value to compare against
     * @return an array of 2 integers: [countAbove, countBelow]
     */
    public int[] countAboveBelowAverage(int[] array, double average) {
        // TODO: Implement this method
        int countAbove=0, countBelow=0;
        for(int i=0;i<array.length;i++) {
            if(array[i]>average) countAbove++;
            else if(array[i]<average) countBelow++;
        }


        return new int[]{countAbove, countBelow};
    }

    public static void main(String[] args) {
        // TODO: Implement the main method

        Ex1ArrayAnalyzer ex1ArrayAnalyzer = new Ex1ArrayAnalyzer();
        int[] array = ex1ArrayAnalyzer.generateArray();
        double average = ex1ArrayAnalyzer.calculateAverage(array);
        int[] count = ex1ArrayAnalyzer.countAboveBelowAverage(array, average);
        System.out.println("Generate array: ");
        for(int i=0;i<array.length;i++) {
            System.out.println("Average: "+" ");
            System.out.println("Above average: "+count[0]);
            System.out.println("Below average: "+count[1]);

        }

    }
}
