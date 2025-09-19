/*package stream;

import java.util.List;
import java.util.stream.Collectors;

public class FlatMapDemo {
    public static void main(String[] args) {
        List<Customer> customers = List.of (
                new Customer("Ram", List.of("1111", "2222")),
                new Customer("Hari", List.of("4567293", "70365879")),
                new Customer("John", List.of("456778", "61756973")),
        );

        List<String> phones = customers.stream()
                .flatMap(customer -> customer.phoneNumbers().stream())
                .collect(Collectors.toList());

        phones.forEach(System.out::println);
    }
}
*/