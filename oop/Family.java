package oop;

import java.util.Scanner;

public class Family {
    String fullName;
    String address;
    Long phone;
    String email;
    String occupation;
    int age;
    float height;
    float weight;

    public Family() {
        System.out.println("Default Constructor");
    }

    public void discuss() {
        System.out.println("Family members are discussing");
    }

    public void cook() {
        System.out.println(this.fullName +" is cooking");
    }

    public void calculateExpenses() {
        System.out.println("Family members are calculating monthly expenses");
    }

    public static void main(String[] args) {
        Family shankar = new Family();
        shankar.fullName = "Shankar Bijukchhe";
        shankar.address = "Pokhara";
        shankar.phone = 23456789L;
        shankar. email = "shankar123@gmail.com";
        shankar.height = 6.2f;
        shankar.weight = 198.4f;
        shankar.age = 56;
        shankar.occupation = "Businessman";

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        Family sharita = new Family();
        sharita.address = "Kathmandu";
        sharita.age = 50;
        sharita.height = 5.4f;
        sharita.occupation = "Housewife";
        sharita.weight = 198.6f;

        System.out.println(shankar.fullName);
        System.out.println(shankar.age);
        System.out.println(shankar.occupation);
        shankar.cook();
        shankar.discuss();

        System.out.println("My name is "+name);
        System.out.println(sharita.age);
        System.out.println(sharita.occupation);

        sharita.calculateExpenses();
        sharita.discuss();

    }

}
