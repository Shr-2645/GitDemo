package array;

import java.util.Arrays;
import java.util.Scanner;

public class ContinueAssignment4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int noOfStudents = sc.nextInt();

        float Total = 0;
        float highestpercentage = 0;
        float lowestpercentage = 100;
        int topstudent = 0;
        int lowstudent = 0;
        int distinction = 0;
        int fail = 0;

        for (int student = 1; student <= noOfStudents; student++) {
            System.out.println("\n Student " + student + ":");

            System.out.print("Enter number of subjects: ");
            byte noOfSubjects = sc.nextByte();

            float[] marks = new float[noOfSubjects];

            for (int i = 0; i < noOfSubjects; i++) {
                System.out.print("Enter marks of subject " + (i + 1) + ": ");
                Float input = sc.nextFloat();

                if(input>100 || input<0) {
                    System.out.print("Invalid! Please enter marks between 0 and 100: ");
                    input = sc.nextFloat();
                }
                marks[i] = input;
                Total += input;
            }
            System.out.println("\nMarks for Student "+student+": ");
            for(int i=0; i<noOfSubjects; i++) {
                System.out.println("Subject "+(i+1)+": "+marks[i]);
            }
            float percentage = (Total/(noOfStudents*100)) * 100;
            System.out.println("Percentage of student "+student+": "+percentage+"%");

            //Division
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

            if(percentage > highestpercentage) {
                highestpercentage = percentage;
                topstudent = student;
            }

            if(percentage < lowestpercentage) {
                lowestpercentage = percentage;
                lowstudent = student;
            }
            if(percentage >= 80) {
                distinction = student;
            }
            if(percentage < 40) {
                fail = student;
            }
        }
        System.out.println("-----------Summary----------");
        System.out.println("The student with highest percentage is student no."+topstudent+ " is "+highestpercentage+"%");
        System.out.println("The student with lowest percentage is student no."+lowstudent+" is "+lowestpercentage+"%");
        System.out.println("The student with distinction is student no."+distinction);
        System.out.println("The student who failed are student no."+fail);
    }
}
