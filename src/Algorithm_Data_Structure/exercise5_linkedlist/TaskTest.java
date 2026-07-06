package Algorithm_Data_Structure.exercise5_linkedlist;

public class TaskTest {

    public static void main(String[] args) {

        TaskLinkedList list = new TaskLinkedList();

        list.addTask(101, "Design Login Page", "Pending");

        list.addTask(102, "Develop Backend API", "In Progress");

        list.addTask(103, "Deploy Project", "Pending");

        list.displayTasks();

        System.out.println("======= SEARCH TASK =======");

        list.searchTask(102);

        list.deleteTask(101);

        list.displayTasks();

    }

}