package isp.lab3.exercise4;

public class Exercise4 {
    public static void main(String[] args) {
        MyPoint p1 = new MyPoint(3, 4, 5);
        MyPoint p2 = new MyPoint(0, 0, 0);

        double d1 = p1.distance(0, 0, 0);
        System.out.println("Distance from p1 to (0, 0, 0): " + d1);

        double d2 = p1.distance(p2);
        System.out.println("Distance from p1 to p2: " + d2);
    }
    }

