package stream;


import oop.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeStream {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("John", "Facebook", "john@gmail.com", 1234, "VA", 37, "Male", "IT", 5500d, 5d),
                new Employee("Justin", "Facebook", "justin@gmail.com", 1234, "TX", 22, "Male", "Account", 8000d, 5d),
                new Employee("Kevin", "Facebook", "kevin@gmail.com", 1234, "VA", 27, "Female", "Account", 11500d, 15d),
                new Employee("Eva", "Facebook", "eva@gmail.com", 1234, "WI", 47, "Female", "IT", 7500d, 4d),
                new Employee("Nisha", "Facebook", "nisha@gmail.com", 1234, "Il", 26, "Male", "HR", 4500d, 7.5d),
                new Employee("Tan", "Facebook", "tan@gmail.com", 1234, "TX", 28, "Male", "IT", 16000d, 3.5d)
        );

        //Grouping by department
       /* employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment))
                        .forEach(dept, emps) -> {
            System.out.println(dept);
            System.out.println(emps);
            emps.forEach(System.out::println);
            System.out.println(); */

           /* employees.stream()
                    .collect(Collectors.groupingBy(Employee::getDepartment))
                    .forEach(dept, emps) -> {
                System.out.println(dept);
                Employee maxSalaryEmp = emps.stream()
                        .max(Comparator.comparing(Employee::getSalary))
                        .get();
                System.out.println(maxSalaryEmp);
        }; */


        //Sort employees by years worked
        employees.stream()
                .sorted(Comparator.comparing(Employee::getYearsWorked, Comparator.reverseOrder()))
                .forEach(System.out::println);


        //Find all employees having maximum salary
        Employee maxSalaryEmployee = employees.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .get();
        System.out.println(maxSalaryEmployee);

        /*


        //Find all employees having minimum salary
        Employee minSalaryEmployee = employees.stream()
                .min(Comparator.comparing(Employee::getSalary))
                .get();
        System.out.println(minSalaryEmployee);


        //Find all employees having maximum salary
        Employee maxSalaryEmployee = employees.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .get();
        System.out.println(maxSalaryEmployee);


        //Find all employees having salary > 10000
        employees.stream()
                .filter(emp -> emp.getSalary() > 10000)
                .forEach(System.out::println);





        //Find all employees who works on IT department
        employees.stream()
                .filter(emp -> emp.getDepartment().equals("IT"))
                .forEach(System.out::println);

        //Find all female employees
       /* employees.stream()
                .filter(emp -> emp.getGender().equals("Female"))
                .forEach(emp -> System.out.println(emp)); */
    }
}
