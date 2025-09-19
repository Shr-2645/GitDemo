package oop.abstraction;

public class Rectangle implements IShape {
    private double length;
    private double breadth;

    public Rectangle(Double length, Double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public void calculateArea() {
        double area = length * breadth;
       System.out.println("Area of rectangle is: "+area);
    }

    @Override
    public void calculateVolume() {

    }

    @Override
    public void calculatePerimeter() {

    }

    @Override
    public void drawShape() {

    }

    public static void main(String[] args) {
        IShape rectangle = new Rectangle(4.0, 3.0);
        rectangle.calculateArea();
    }
}
