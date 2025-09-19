package oop.polymorphism;

class Dog extends Animal {
    public void makeSound() {
        System.out.println("Dog barks");
    }

    public void eat() {
        System.out.println("Dog eats meat");
    }
}

public class Animal {

    private String name;
    private String type;

    public void makeSound() {
        System.out.println("Animal makes sound");
    }

    public void eat() {
        System.out.println("Animal eats");
    }

    public static void main(String[] args) {
        //Dog dog = new Dog();
        Animal dog = new Dog();
        dog.makeSound();
        dog.eat();
    }
}
