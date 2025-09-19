package array;

import java.util.Arrays;
import java.util.Scanner;

public class SubjectAssignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       /* float[] marks = new float[7];

        System.out.print("Enter marks of first subject: ");
        marks[0] = sc.nextFloat();

        System.out.print("Enter marks of second subject: ");
        marks[1] = sc.nextFloat();

        System.out.print("Enter marks of third subject: ");
        marks[2] = sc.nextFloat();

        System.out.print("Enter marks of fourth subject: ");
        marks[3] = sc.nextFloat();

        System.out.print("Enter marks of fifth subject: ");
        marks[4] = sc.nextFloat();

        System.out.print("Enter marks of sixth subject: ");
        marks[5] = sc.nextFloat();

        System.out.println("Subject 1: " + marks[0]);
        System.out.println("Subject 2: " + marks[1]);
        System.out.println("Subject 3: " + marks[2]);
        System.out.println("Subject 4: " + marks[3]);
        System.out.println("Subject 5: " + marks[4]);
        System.out.println("Subject 6: " + marks[5]);
        System.out.println("Subject 7: " + marks[6]);
        */

        System.out.print("Enter total number of subjects: ");
        byte noOfSubjects = sc.nextByte();

        float[] marks = new float[noOfSubjects];

        for(int i = 0; i<noOfSubjects; i++) {
            System.out.println("Enter marks of Subjects "+(i+1)+": ");
            marks[i] = sc.nextFloat();
        }
        System.out.println(Arrays.toString(marks));
    }
}
