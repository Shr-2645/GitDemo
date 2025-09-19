package oop;

//jasko euta matra parent xa tyo vaneko single inheritance ho and this is single inheritance
public class FullTimeEmployee extends Employee{
    private Double salary;

    public FullTimeEmployee() {
        super("Hari");
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Double getSalary() {
        return this.salary;
    }

    public void calculateBonus() {
        System.out.println("Bonus is: "+this.getSalary()*0.1);
    }

    public static void main(String[] args) {
        FullTimeEmployee ram = new FullTimeEmployee();
        ram.setName("Rajan");
        ram.setCompany("Facebook");
        ram.setSalary(100000d);
        ram.calculateBonus();

        FullTimeEmployee john = new FullTimeEmployee();
        john.setName("John");
        john.setCompany("Facebook");
        john.setSalary(200000d);
        john.calculateBonus();

    }
}
