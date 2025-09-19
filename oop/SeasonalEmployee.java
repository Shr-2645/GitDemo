package oop;

public class SeasonalEmployee extends PartTimeEmployee{

    private String season;

    public SeasonalEmployee() {
        super();
        System.out.println("Seasonal employee constructor called");
    }

    public static void main(String[] args) {
        SeasonalEmployee justin =new SeasonalEmployee();
        justin.setNoOfHoursWorked(10f);
        justin.setPerHourRate(50f);
        justin.totalSalary();
        justin.calculateTax();
    }
}
