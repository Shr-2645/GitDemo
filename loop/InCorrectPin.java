package loop;

import java.util.Scanner;

public class InCorrectPin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int incorrectPinCount = 1;
        do{
            System.out.print("Enter pin: ");
            int userPin = sc.nextInt();

            if (incorrectPinCount == 3) {
                System.out.println("Last chance to enter correct pin");
        }
        if (userPin != 1234)
            incorrectPinCount++;
        } while (incorrectPinCount <= 4);
    }
}


