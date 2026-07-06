package Algorithm_Data_Structure.exercise4_employee;

public class EmployeeTest {

    public static void main(String[] args) {

        EmployeeManagement management = new EmployeeManagement();

        management.addEmployee(new Employee(101, "Harshan", "Developer", 65000));

        management.addEmployee(new Employee(102, "Rahul", "Tester", 50000));

        management.addEmployee(new Employee(103, "Priya", "Manager", 90000));

        management.traverseEmployees();

        System.out.println("======= SEARCH EMPLOYEE =======");

        Employee employee = management.searchEmployee(102);

        if (employee != null)
            System.out.println(employee);
        else
            System.out.println("Employee Not Found.\n");

        management.deleteEmployee(101);

        management.traverseEmployees();

    }

}