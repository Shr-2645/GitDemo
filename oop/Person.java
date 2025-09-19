package oop;

import java.util.Scanner;

public class Person {
    //Attributes/Properties
    String fullName; //
    String address;
    String dob;
    String email;
    long phone;
    Float salary;
    String occupation;
    Float height;
    Float weight;

    //Default Constructor
    public Person() {
       System.out.println("Creating object");
    }

    //Behavior/Action
    public void speak() {
        System.out.println("Person is speaking");

    }

    public void eat() {
        System.out.println("Person is eating");
    }

    public void walk() {
    System.out.println(this.fullName + " is walking");
    }

    public static void main(String[] args) {
       //Object,Instance
       //Object creation syntax
       //ClassName objectName = new ClassName();
        Person shraddha = new Person(); //shraddha = reference variable/object name
         Scanner sc = new Scanner(System.in); System.out.print("Enter name: "); String name = sc.nextLine();
        shraddha.fullName = "Shraddha Bijukchhe";
        shraddha.address = "Boston";
        shraddha.email = "shr.b@gmail.com";
        shraddha.phone = 123456789L;
        shraddha.salary = 79999F;
        shraddha.occupation = "Java Developer";
        shraddha.height = 5.4F;
        shraddha.weight = 132.0F;

        /*Person benajil = new Person();
        benajil.fullName = "Benajil Rai";
        benajil.address = "Virginia";
        benajil.email ="benajil.rai@gmail.com";
        benajil.phone = 54678932L;
        benajil.height = 5.1F;
        benajil.weight = 176.9F;
        benajil.occupation = "CEO";

        System.out.println(benajil.email);

        benajil.eat();*/
        shraddha.walk();
    }
}
