package collection;

import oop.Employee; // yesle oop ma vayeko Employee class ko constructor call garxa

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class EmployeeList {
    public static void main(String[] args) {
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("Hari"));
        employeeList.add(new Employee("Ram"));


        Iterator<Employee> empIterator = employeeList.iterator();
        while(empIterator.hasNext()) {
            if(empIterator.next().getName().equals("Hari")) {
                empIterator.remove();
            }
        }
        for(Employee employee: employeeList) {
            System.out.println(employee);
        }
    }
}
