import java.util.Scanner;

public class ArithmeticOperator {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
       // float num1 = sc.nextFloat();
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

      //  int total = num1 + num2;
      //  float total = num1 - num2;
      //  float total = num1 * num2;
       // int total = num1 / num2;
        int total = num1 % num2; // Modulus or Remainder
        System.out.println("Total is: "+total);
    }
}
