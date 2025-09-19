package methods;

import java.util.Scanner;

public class MethodIntro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter a number");
        int num1 = sc.nextInt();

        if(num1 % 2 == 0) {
            System.out.println(num1 + "is even");
        } else {
            System.out.println(num1 + "is odd.");
        }

        System.out.print("Enter another number");
        int num2 = sc.nextInt();

        if(num2 % 2 == 0) {
            System.out.println(num2 + "is even");
        } else {
            System.out.println(num2 + "is odd.");
        }

        System.out.print("\nEnter another  number");
        int num3 = sc.nextInt();

        if(num3 % 2 == 0) {
            System.out.println(num3 + "is even");
        } else {
            System.out.println(num3 + "is odd.");
        }


    }
}
