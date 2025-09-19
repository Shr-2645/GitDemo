package loop;

public class NaturalNumbersAssignment {
    public static void main(String[] args) {
      //for loop:
     /*   int sum = 0;

        for(int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("Total sum is: "+sum);
    } */

       // While loop:
       /* int i = 1;
        int sum = 0;

        while(i <= 100) {
            sum += i;
            i++;
        }
        System.out.println("Total sum is: "+sum);
    }  */

      /*  int i = 1;
        int sum = 0;
        do {
            sum += i;
            i++;
        } while(i <= 100);
        System.out.println(sum);
    } */

        int i = 1, sum = 0;

        do {
         if (i > 0) {
                sum += i;
            }
            i++;
        } while (i <= 100);
        System.out.println("Sum of all natural numbers is: "+sum);
        }

}
