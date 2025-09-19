package thread;

public class Calculator {
    public static void printState(String state) {
        System.out.println(state);
        System.out.println("test");
        System.out.println("completed");
    }

    public static void main(String[] args) {
      /*  int num1 = 80;
        int num2 = 10;
        if (num1 > num2) {
            System.out.println(num1 + " is greater");
        } else {
            System.out.println(num2 + " is greater");
        }
    }*/


        String[] states = {"Virginia", "Texas", "Ohio", "California", "New York"};
        for (String state : states) {
            String s = state.toUpperCase();
            printState(s);
        }
    }
}
