import java.util.Scanner;

public class OperatorAssignment2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Senior Citizen?: ");
        boolean seniorcitizen = sc.nextBoolean();

        System.out.print("Student?: ");
        boolean isStudent = sc.nextBoolean();

        boolean eligiblefordiscount = seniorcitizen || isStudent;
        System.out.println("Got Discount: "+eligiblefordiscount);
    }
}
