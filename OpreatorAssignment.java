import thread.Operator;

import java.util.Scanner;

public class OpreatorAssignment {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Age >= 18: ");
        boolean Age = sc.nextBoolean();

        System.out.print("Is citizen of the country?: ");
        boolean Citizen = sc.nextBoolean();

        boolean canVote = Age && Citizen;
        System.out.println("Can I vote: "+canVote);

    }
}
