package employee;

public class Employee {

    private int employeeId;
    private String employeeName;
    private String department;
    private double salary;

    public Employee(int employeeId, String employeeName, String department, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void display() {

        System.out.println(employeeId + " | " +
                employeeName + " | " +
                department + " | Salary : Rupees " + salary);

    }

}