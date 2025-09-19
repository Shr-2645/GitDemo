package oop;

public class EmployeeTest {
    public static void main(String[] args) {
      //  new Employee().increaseSalary();
        Employee ram = new Employee("Hari");
        ram.setName("Ram");
        ram.setCompany("Facebook");
        System.out.println("Name is: "+ram.getName());
        System.out.println("Company is: "+ram.getCompany());
       // new Employee().calculateTax();
    }
}
