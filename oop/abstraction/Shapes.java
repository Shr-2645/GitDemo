package oop.abstraction;

public abstract class Shapes {

  private Double length;

    public abstract void calculateArea(); //abstract method, without body, definition

    public abstract void calculateVolume();

    public abstract void calculatePerimeter();

    public void concreteMethod() {
        System.out.println("This is concrete method");
    }
}


/*public abstract class Payment {
    public abstract void makePayment();
    public abstract void cancelPayment();
}*/