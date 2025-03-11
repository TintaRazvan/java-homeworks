package isp.lab3.exercise2;

public class Rectangle {
    private int length;
    private int width;
    private String color;

    public Rectangle(int length, int width, int color) {
        this.length = 2;
        this.width = 1;
        this.color="red";

    }
    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
        this.color="red";
    }
    public Rectangle(int length, int width, String color) {
        this.length = length;
        this.width = width;
        this.color=color;
    }
    public int getLength() {
        return length;
    }
    public int getWidth() {
        return width;
    }
    public String getColor() {
        return color;
    }
    public int getPerimeter() {
        return (length + width)*2;

    }
    public int getArea() {
        return length*width;
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "length=" + length +
                ", width=" + width +
                ", color='" + color + '\'' +
                '}';
    }
}
