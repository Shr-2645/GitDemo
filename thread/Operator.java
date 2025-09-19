package thread;

import java.util.Scanner;
//Write a program to print the sum of digits of a number using a do-while loop.
public class Operator {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number: ");
        int num = sc.nextInt();
        int sum = 0;

        do {
            int digit = num % 10;
            sum += digit;
            num = num / 10;
        } while (num > 0);
        System.out.println(sum);
    }
}





