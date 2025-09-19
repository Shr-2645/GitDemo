package exception;

import java.util.Scanner;

public class VoterValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter your age: ");
        byte age = sc.nextByte();
        try {
            if (age < 18) {
                throw new InvalidVoterException("Invalid voter!");
            } else {
                System.out.println("Valid voter");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Validation completed");
    }
}
