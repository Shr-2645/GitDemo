package functionalinterface;

public class FIDemo {
    public static void main(String[] args) {
        //    FunctionalInterfaceDemo fi = (str) -> System.out.println(str.toUpperCase());
        //    fi.test("Raju");
        //    fi.test("Ram");

        FunctionalInterfaceDemo fiDemo = (n1, n2) -> {
            int sum = n1 + n2;
            return sum;
        };
        int sum = fiDemo.add(40, 5);
        System.out.println(sum);
    }

  //  public void test(String name) {
   //     System.out.println(name);
   // }
    //test("Raju");
}
