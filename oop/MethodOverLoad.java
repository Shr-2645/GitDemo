package oop;

public class MethodOverLoad {

    public void add() {

    }

    public void add(int n1, int n2) {

    }

    public void add(double n1, double n2) {

    }

    public void add(int n1, int n2, int n3) {

    }

    public static void main(String[] args) {
        MethodOverLoad methodOverLoad = new MethodOverLoad();
        methodOverLoad.add();
        methodOverLoad.add(2, 3);
        methodOverLoad.add(4, 5, 6);
    }
}
