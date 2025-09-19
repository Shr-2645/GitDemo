package oop;

public class PartTimeEmployee extends Employee{
    //Parent/Super/Main Class -> Employee
    //Child/SubClass/Derived Class -> PartTimeEmployee
    private Float perHourRate;
    private Float noOfHoursWorked;

    public void setPerHourRate(Float perHourRate) {
        this.perHourRate = perHourRate;
    }

    public Float getPerHourRate() {
        return this.perHourRate;
    }

    public void setNoOfHoursWorked(Float noOfHoursWorked) {
        this.noOfHoursWorked = noOfHoursWorked;
    }

    public Float getNoOfHoursWorked() {
        return this.noOfHoursWorked;
    }

    public void totalSalary() {
        System.out.println("Total earned: "+(noOfHoursWorked * perHourRate));
    }

    public PartTimeEmployee() {
        super("Hari"); //call parent constructor
        System.out.println("PartTimeEmployee constructor called");
    }

    public static void main(String[] args) {
        PartTimeEmployee emp1 = new PartTimeEmployee();
        emp1.setName("Raju");
        emp1.setCompany("Google");
        emp1.perHourRate = 15f;
        emp1.noOfHoursWorked = 40f;
        emp1.totalSalary();
        emp1.increaseSalary();
        emp1.calculateBonus();

    }

}
