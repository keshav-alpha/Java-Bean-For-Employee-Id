class Employee {
    // Private fields
    private int empID;
    private String name;
    private double salary;
    private String designation;
    private String department;

    // Default constructor
    public Employee() {}

    // Parameterized constructor
    public Employee(int empID, String name, double salary, String designation, String department) {
        this.empID = empID;
        this.name = name;
        this.salary = salary;
        this.designation = designation;
        this.department = department;
    }

    // Getters and Setters
    public int getEmpID() {
        return empID;
    }

    public void setEmpID(int empID) {
        this.empID = empID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}

public class EmployeeTest {
    public static void main(String[] args) {

        // Creating Employee object
        Employee emp = new Employee(101, "John Doe", 45000.0, "Developer", "IT");

        // Displaying information
        System.out.println("Employee ID: " + emp.getEmpID());
        System.out.println("Name: " + emp.getName());
        System.out.println("Salary: " + emp.getSalary());
        System.out.println("Designation: " + emp.getDesignation());
        System.out.println("Department: " + emp.getDepartment());
    }
}
