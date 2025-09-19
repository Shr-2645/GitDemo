package collection;

import oop.Employee;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StateList {
    public static void main(String[] args) {
        List<String> stateList = new ArrayList<>();
        stateList.add("VA");
        stateList.add("TX");
        stateList.addAll(List.of("WI", "IL"));

        //System.out.println(stateList.get(1));
        //System.out.println(stateList.isEmpty());
        //System.out.println(stateList.size());
        //stateList.remove("TX");
        //stateList.removeAll(List.of("WI", "IL"));
        //stateList.clear();
        //System.out.println(stateList.size());
        //System.out.println(stateList.contains("MN"));

       /* for(String state: stateList) {
            System.out.println(state);
        } */

        Iterator iterator = stateList.iterator();
        while(iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Hari"));
        employees.add(new Employee("Hari"));
    }
}
