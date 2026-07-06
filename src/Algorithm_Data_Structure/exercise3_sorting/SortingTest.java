package Algorithm_Data_Structure.exercise3_sorting;

public class SortingTest {

    public static void main(String[] args) {

        Order[] orders = {

                new Order(101, "Harshan", 4500),

                new Order(102, "Rahul", 1800),

                new Order(103, "Priya", 6200),

                new Order(104, "Arun", 3200),

                new Order(105, "Kiran", 5100)

        };

        System.out.println("===== Bubble Sort =====\n");

        SortAlgorithms.bubbleSort(orders);

        SortAlgorithms.display(orders);

        Order[] orders2 = {

                new Order(101, "Harshan", 4500),

                new Order(102, "Rahul", 1800),

                new Order(103, "Priya", 6200),

                new Order(104, "Arun", 3200),

                new Order(105, "Kiran", 5100)

        };

        System.out.println("===== Quick Sort =====\n");

        SortAlgorithms.quickSort(orders2, 0, orders2.length - 1);

        SortAlgorithms.display(orders2);

    }

}