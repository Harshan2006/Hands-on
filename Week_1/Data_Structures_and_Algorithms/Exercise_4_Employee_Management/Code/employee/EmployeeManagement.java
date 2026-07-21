package employee;

public class EmployeeManagement {

    private Employee[] employees = new Employee[10];
    private int count = 0;

    public void addEmployee(Employee employee) {

        employees[count++] = employee;

    }

    public void displayEmployees() {

        System.out.println("===== EMPLOYEE DETAILS =====");

        for (int i = 0; i < count; i++) {

            employees[i].display();

        }

    }

    public void searchEmployee(int id) {

        for (int i = 0; i < count; i++) {

            if (employees[i].getEmployeeId() == id) {

                System.out.println("\nEmployee Found");

                employees[i].display();

                return;

            }

        }

        System.out.println("\nEmployee Not Found");

    }

}