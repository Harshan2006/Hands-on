package employee;

public class EmployeeTest {

    public static void main(String[] args) {

        EmployeeManagement management = new EmployeeManagement();

        management.addEmployee(new Employee(101, "Harshan", "IT", 55000));

        management.addEmployee(new Employee(102, "Rahul", "HR", 48000));

        management.addEmployee(new Employee(103, "Kiran", "Finance", 60000));

        management.displayEmployees();

        management.searchEmployee(102);

    }

}