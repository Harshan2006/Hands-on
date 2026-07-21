package linkedlist;

public class TaskTest {

    public static void main(String[] args) {

        TaskLinkedList list = new TaskLinkedList();

        list.addTask(101, "Design UI", "Completed");

        list.addTask(102, "Develop Backend", "In Progress");

        list.addTask(103, "Testing", "Pending");

        list.displayTasks();

    }

}