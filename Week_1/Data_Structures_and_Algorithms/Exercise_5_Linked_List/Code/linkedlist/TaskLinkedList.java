package linkedlist;

public class TaskLinkedList {

    private Task head;

    public void addTask(int id, String name, String status) {

        Task newTask = new Task(id, name, status);

        if (head == null) {

            head = newTask;

            return;

        }

        Task current = head;

        while (current.next != null) {

            current = current.next;

        }

        current.next = newTask;

    }

    public void displayTasks() {

        Task current = head;

        System.out.println("===== TASK LIST =====");

        while (current != null) {

            System.out.println(
                    current.taskId + " | " +
                    current.taskName + " | " +
                    current.status);

            current = current.next;

        }

    }

}