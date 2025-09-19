package exception;

import java.util.Scanner;

public class LiquorAgeValidate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter your age: ");
        byte age = sc.nextByte();

        try {
            if(age <= 21) {
                throw new InvalidLiquorAgeException("Invalid age!");
            } else
                System.out.println("Valid age to buy alcohol");
            } catch (Exception e) {
                e.printStackTrace();
            }
        System.out.println("Age verification completed");
        }
    }

