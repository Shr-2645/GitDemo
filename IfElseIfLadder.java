import java.util.Scanner;

public class IfElseIfLadder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your percentage: ");
        float percentage = sc.nextFloat();

        if(percentage >= 80) {
            System.out.println("Distinction");
        } else if(percentage >= 70) {
            System.out.println("First Division");
        } else if(percentage >= 60) {
            System.out.println("Second Division");
        } else if(percentage >= 50) {
            System.out.println("Third Division");
        } else if(percentage >= 40) {
            System.out.println("Pass");
        } else {
            System.out.println("Sorry! failed");
        }
    }
}
