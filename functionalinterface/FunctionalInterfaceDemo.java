package functionalinterface;

//single abstract method
public interface FunctionalInterfaceDemo {

    //abstract method can be only one
    //public void test(String name);
    //public void add(int n1, int n2);
    public int add(int n1, int n2);

    //default method can be many
    public default void display() {
        System.out.println("test");
    }

    public default void display1() {
        System.out.println("test");
    }

}
