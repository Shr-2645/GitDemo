import java.util.Scanner;

public class LogicalOperator {
    public static void main(String [] args) {
        //AND operator is used when all the conditions are TRUE, then only the output is True
        Scanner sc = new Scanner(System.in);
        System.out.print("Has money: ");
        boolean hasMoney = sc.nextBoolean();

        System.out.print("Parents allowed? ");
        boolean parentsAllowed = sc.nextBoolean();

        boolean isGoing = hasMoney && parentsAllowed;
        System.out.println("Am I going: "+isGoing);




    }
}
