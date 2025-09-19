package methods;

import java.util.Scanner;

public class MethodVariations {
    //Return Type
    //Parameter, argument - input

    //1.No return(void), no parameter
    public static void addNumbers1() {
        int num1 = 5, num2 =10;
        int total = num1 + num2;
        System.out.println("Total sum is: "+total);
    }

    //2.No return(void), having parameter
    public static void addNumbers2(int n1, int n2) {
        int total = n1+n2;
        System.out.println("Total sum is: "+total);
    }

    //3.Has return type(other than void), no parameter
    public static int addNumbers3() {
        int n1 = 9, n2 = 8;
        int total = n1 + n2;
        return total;
    }

    //4.Has return type(other than void), having parameter
    public static double addNumbers4(double n1, double n2, double n3) {
        double total = n1 + n2 + n3;
        return total;
    }

    public static void main(String[] args) {
        //addNumbers1();
        //addNumbers2(100, 200);
        /*int result = addNumbers3();
        System.out.println("Result is: "+result);*/
       double sum = addNumbers4(10.5, 2.5, 2.0);
       System.out.println("Total sum is: "+sum);
    }
}
