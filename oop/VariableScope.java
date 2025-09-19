package oop;

public class VariableScope {
    int instance;//instance ma static lekhdaina
    static int n;
    public void test() {
        System.out.println(n);
        System.out.println(new VariableScope().instance);
    }

    public static void main(String[] args) {
        boolean check = true;
        int num = 5; // java does not  initialize local variable
        if(check) { // local
            num = 2;
            System.out.println(num);
        }

        System.out.println(n);

        System.out.println(new VariableScope().instance);
    }
}
