package array;

import java.util.Arrays;
import java.util.Scanner;

public class Assignment4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        byte noOfSubjects = sc.nextByte();

        float[] marks = new float[noOfSubjects];
        float total = 0;

        //Validating marks to be between 0 to 100
        for(int i = 0; i<noOfSubjects; i++) {
            System.out.print("Enter marks of Subjects "+(i+1)+": ");
            float input = sc.nextFloat();

            if (input > 100 || input < 0) {
                System.out.print("Invalid! Please enter valid marks: ");
                input = sc.nextFloat();
            }
            marks[i] = input;
            total += marks[i];
        }
        System.out.println("\nMarks Entered:");
        for(int i=0; i<noOfSubjects; i++) {
            System.out.println("Subject "+(i+1)+ ": "+marks[i]);
        }
        //Percentage Calculation:
        float percentage = (total / (noOfSubjects * 100)) * 100;
        System.out.println("The Percentage of a student is: "+percentage+"%");

        //Division of the student:
        if (percentage >= 80) {
            System.out.println("The student secured Distinstion");
        } else if (percentage >= 70) {
            System.out.println("The student secured First Division");
        } else if (percentage >= 60) {
            System.out.println("The student secured Second Division");
        } else if (percentage >= 50) {
            System.out.println("The student secured Third Division");
        } else if (percentage >= 40) {
            System.out.println("Pass");
        } else {
            System.out.println("Sorry! Fail");
        }
    }
}
