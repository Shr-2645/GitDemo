import java.util.Scanner;

public class IfStatement {
    public static void main(String[] args) {
        float balance = 5000.5f;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount to withdraw: ");
        int withdrawAmount = sc.nextInt();

        if (withdrawAmount <= balance) { //true
            System.out.println("Please collect money");
        } else {
            System.out.println("Sorry! In sufficient balance");
        }
    }
}
