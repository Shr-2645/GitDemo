package functionalinterface;

import oop.Employee;

import java.util.List;
import java.util.function.*;

public class InbuiltFunctionalnterfaces {
    public static void main(String[] args) {
        Predicate<Integer> predicate = (num) -> num % 2 == 0;
        boolean result = predicate.test(15);
        System.out.println("Is Even?" +result);

        BiPredicate<String, String> biPredicate = (str1, str2) -> str1.length() > str2.length();
        boolean check = biPredicate.test("abcd", "raju");
        System.out.println("str1 is longer that str2?" +check);




   /* public static void main(String[] args) {
        //Supplier<String> supplier = () -> {
           // return "Hello Students";
        //Supplier<List<Integer>> supplier = () -> {
       // return List.of(1,2,3,4,46,3564,54);

        Supplier<List<Employee>> supplier = () -> {
            return List.of(new Employee("Ram"), new Employee("Raju"), new Employee("Tam"));
        };

        List<Employee> employees = supplier.get();
        System.out.println(employees);

         // List<Integer> values = supplier.get();
         // System.out.println(values);

       // String value = supplier.get();
       // System.out.println(value);


      /*  Consumer<String> consumer = (name) -> System.out.println(name.toUpperCase());
        consumer.accept("Ram");

        BiConsumer<Integer, Integer> biconsumer = (num1, num2) -> System.out.println(num1 + num2);
        biconsumer.accept(10, 20); */

       // Function<String, String> function = (state) -> state.toUpperCase();
       // Function<String, String> function = (state) -> {
     /*  Function<String, Integer> function = (state) -> {
               int num = 5;
               return 100;
              //  return state.toUpperCase();
            };
        Integer result = function.apply("texas");
        System.out.println("State is "+result);

        BiFunction<Integer, Integer, Long> biFunction = (num1, num2) -> {
            return (long) (num1 + num2);
        };
        Long result1 = biFunction.apply(5, 10);
        System.out.println("Sum is "+result1);*/
        }
    }




