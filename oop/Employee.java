package oop;

//Building blocks of object oriented programming/OOP features, characteristics
//1.Encapsulation: process of wrapping related data and method together in a same class
//2.Inheritance
//3.Polymorphism
//4.Abstraction
public class Employee {
    private String name;
    private String company;
    private String email;
    private String phone;
    private String address;
    private Byte age;
    private String gender;
    private String department;
    private Double salary;
    private Double yearsWorked;


    public Employee() {
        System.out.println("Employee constructor called");
    }

    public Employee(String name) {
        // yo duita line le collection ma vako EmployeeList ma use hunxa ("Hari) or ("Ram ") vanne ma
        this.name = name;
        this.company = company;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.age = age;
        this.gender = gender;
        this.department = department;
        this.salary = salary;
        this.yearsWorked = yearsWorked;

    }

    public Employee(String john, String facebook, String mail, int i, String il, int i1, String male, String hr, double v, double v1) {
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setCompany(String c) {
        this.company = c;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Byte getAge() {
        return age;
    }

    public void setAge(Byte age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Double getYearsWorked() {
        return yearsWorked;
    }

    public void setYearsWorked(Double yearsWorked) {
        this.yearsWorked = yearsWorked;
    }

    public String getCompany() {
        return this.company;
    }


    public void increaseSalary() {}

    public void calculateBonus() {}

    public void calculateTax() {}

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", company='" + company + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", yearsWorked=" + yearsWorked +
                '}';
    }
}
