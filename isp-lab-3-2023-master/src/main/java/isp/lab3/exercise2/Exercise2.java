package isp.lab3.exercise2;

public class Exercise2 {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(2,1);
        System.out.println(r1);
        System.out.println("Length: " + r1.getLength());
        System.out.println("Width: " + r1.getWidth());
        System.out.println("Color: " + r1.getColor());
        System.out.println("Perimeter: " + r1.getPerimeter()); // 6
        System.out.println("Area: " + r1.getArea()); // 2

        System.out.println();

        Rectangle r2 = new Rectangle(5, 3, "blue");
        System.out.println(r2);
        System.out.println("Length: " + r2.getLength());
        System.out.println("Width: " + r2.getWidth());
        System.out.println("Color: " + r2.getColor());
        System.out.println("Perimeter: " + r2.getPerimeter()); // 16
        System.out.println("Area: " + r2.getArea()); // 15
    }
}
