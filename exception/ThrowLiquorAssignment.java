package exception;

import java.util.Scanner;

public class ThrowLiquorAssignment {
    public static void validateLiquorAge(byte age) throws InvalidLiquorAgeException {
        if (age < 21) {
            throw new InvalidLiquorAgeException("Invalid age to purchase liquor");
        } else {
            System.out.println("Valid age to buy liquor");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        byte age = sc.nextByte();
        try {
            validateLiquorAge(age);
        } catch(InvalidLiquorAgeException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Age verification completed");
    }
}
