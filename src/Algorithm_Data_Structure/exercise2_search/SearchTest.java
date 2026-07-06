package Algorithm_Data_Structure.exercise2_search;

public class SearchTest {

    public static void main(String[] args) {

        Product[] products = {

                new Product(101, "Laptop", "Electronics"),
                new Product(102, "Keyboard", "Accessories"),
                new Product(103, "Mouse", "Accessories"),
                new Product(104, "Monitor", "Electronics"),
                new Product(105, "Printer", "Office")

        };

        System.out.println("===== LINEAR SEARCH =====");

        Product product1 =
                SearchAlgorithms.linearSearch(products, "Mouse");

        if (product1 != null)
            System.out.println(product1);
        else
            System.out.println("Product Not Found");

        System.out.println("===== BINARY SEARCH =====");

        Product product2 =
                SearchAlgorithms.binarySearch(products, "Monitor");

        if (product2 != null)
            System.out.println(product2);
        else
            System.out.println("Product Not Found");

    }

}