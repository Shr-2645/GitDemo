package loop;

public class SquareAssignment {
    public static void main(String[] args) {

    /*    for(int i = 1; i <= 10; i++) {
           int square = i * i;
            System.out.println("Square of first ten numbers: " + square);
        } */

       /* int i = 1;
        int square = 0;
        while (i <= 10) {
            square = i * i;
            i++;
            System.out.println("Square of first 10 numbers: " + square);
        } */

      /*  int i = 1;
        int square = 0;
        do {
            square = i*i;
            System.out.println("Square of "+i+ " is "+square);
            i++;
        } while (i <= 10); */

        int i = 1;
        int square = 0;
        do {
            if (i > 0) {
                square = i * i;
                System.out.println("Square of " + i + " is " + square);
            }
            i++;
        } while (i <= 10);
    }
}
