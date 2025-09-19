package exception;

import java.util.Scanner;

public class ThrowsDemo {
        public static void validateVoter(byte age) throws InvalidVoterException {
                if (age < 18) {
                    throw new InvalidVoterException("Invalid voter!");
                } else {
                    System.out.println("Valid voter");
                }
            }

            public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Please enter your age: ");
            byte age = sc.nextByte();
            try {
                validateVoter(age);
            } catch (InvalidVoterException e) {
                System.out.println(e.getMessage());
            }
            System.out.println("Validation completed");
        }
    }
