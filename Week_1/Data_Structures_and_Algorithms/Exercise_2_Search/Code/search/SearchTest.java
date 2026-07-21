package search;

public class SearchTest {

    public static void main(String[] args) {

        Product[] products = {

                new Product(101, "Keyboard", 1200),

                new Product(102, "Laptop", 65000),

                new Product(103, "Monitor", 15000),

                new Product(104, "Mouse", 500),

                new Product(105, "Printer", 9000)

        };

        System.out.println("===== Linear Search =====");

        Product product1 = SearchAlgorithms.linearSearch(products, 103);

        if (product1 != null) {

            product1.display();

        }

        System.out.println();

        System.out.println("===== Binary Search =====");

        Product product2 = SearchAlgorithms.binarySearch(products, 104);

        if (product2 != null) {

            product2.display();

        }

    }

}