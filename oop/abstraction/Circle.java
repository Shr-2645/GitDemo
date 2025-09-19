package oop.abstraction;

public class Circle extends Shapes {
    private Float radius;

    public Circle(Float radius) {
        this.radius = radius;
    }

    @Override
    public void calculateArea() {
        double area = Math.PI * radius * radius;
        System.out.println("Circle area is "+radius);
    }

    @Override
    public void calculateVolume() {

    }

    @Override
    public void calculatePerimeter() {

    }

    public static void main(String[] args) {
        float radius = 2.0f;
        Shapes circle = new Circle(2.0f);
        circle.calculateArea();
    }
}
