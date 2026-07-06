package Algorithm_Data_Structure.exercise5_linkedlist;

public class TaskLinkedList {

    private Task head;

    public void addTask(int id, String name, String status) {

        Task newTask = new Task(id, name, status);

        if (head == null) {
            head = newTask;
        } else {

            Task temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newTask;
        }

        System.out.println("Task Added Successfully.\n");

    }

    public void searchTask(int id) {

        Task temp = head;

        while (temp != null) {

            if (temp.taskId == id) {

                System.out.println("Task Found\n");
                System.out.println(temp);
                return;

            }

            temp = temp.next;

        }

        System.out.println("Task Not Found.\n");

    }

    public void displayTasks() {

        System.out.println("======= TASK LIST =======");

        if (head == null) {

            System.out.println("No Tasks Available.\n");
            return;

        }

        Task temp = head;

        while (temp != null) {

            System.out.println(temp);
            temp = temp.next;

        }

    }

    public void deleteTask(int id) {

        if (head == null) {
            System.out.println("List Empty.\n");
            return;
        }

        if (head.taskId == id) {

            head = head.next;
            System.out.println("Task Deleted Successfully.\n");
            return;

        }

        Task current = head;
        Task previous = null;

        while (current != null && current.taskId != id) {

            previous = current;
            current = current.next;

        }

        if (current == null) {

            System.out.println("Task Not Found.\n");
            return;

        }

        previous.next = current.next;

        System.out.println("Task Deleted Successfully.\n");

    }

}