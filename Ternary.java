import java.util.Scanner;

public class Ternary {
    public static void main(String[] args) {
        float balance = 5000.5f;
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        String evenOdd = number % 2 == 0? "Even" : "Odd";
        System.out.println(number + " is "+evenOdd);
    }
}
