package oop.abstraction;

public interface IShape {

    final Double length = 4.0;

    void calculateArea();  //abstract method

    void calculateVolume();

    void calculatePerimeter();

    void drawShape();
}
