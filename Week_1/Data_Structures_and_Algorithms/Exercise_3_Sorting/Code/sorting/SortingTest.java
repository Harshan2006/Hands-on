package sorting;

public class SortingTest {

    public static void main(String[] args) {

        Order[] orders = {

                new Order(101, "Harshan", 2500),

                new Order(102, "Rahul", 1500),

                new Order(103, "Kiran", 4200),

                new Order(104, "Arun", 1800)

        };

        System.out.println("===== Bubble Sort =====");

        SortAlgorithms.bubbleSort(orders);

        for (Order order : orders) {

            order.display();

        }

        System.out.println();

        Order[] orders2 = {

                new Order(101, "Harshan", 2500),

                new Order(102, "Rahul", 1500),

                new Order(103, "Kiran", 4200),

                new Order(104, "Arun", 1800)

        };

        System.out.println("===== Quick Sort =====");

        SortAlgorithms.quickSort(orders2, 0, orders2.length - 1);

        for (Order order : orders2) {

            order.display();

        }

    }

}