package loop;

public class ProductionAssignment {
    public static void main(String[] args) {

      /*  //for each
        long product = 1;
        for(int i = 1; i <= 50; i++) {
            product *= i;
        }
        System.out.println("Production of first natural numbers is:  "+product);
    } */

      /*  long product = 1;
        int i = 1;
        while (i <= 50) {
            product *= i;
            i++;
        }
        System.out.println("Production of first 50 natural number is: " + product);
    }  */

      /*  int i = 1;
        long product = 1;
        do {
            product *= i;
            i++;
        } while (i <= 50);
        System.out.println("The production of first 50 numbers is: " + product);
    } */

        int i = 1;
        long product = 1;
        do {
            if (i > 0) {
                product *= i;
            }
            i++;
        } while (i <= 50);
        System.out.println("The production of first 50 numbers is: " + product);
    }
}
