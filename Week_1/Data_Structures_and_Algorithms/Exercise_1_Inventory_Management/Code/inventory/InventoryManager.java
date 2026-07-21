package inventory;

public class InventoryManager {

    private Product[] products = new Product[10];
    private int count = 0;

    public void addProduct(Product product) {
        products[count++] = product;
    }

    public void displayProducts() {

        System.out.println("\n===== INVENTORY =====");

        for (int i = 0; i < count; i++) {
            products[i].display();
        }
    }

    public void searchProduct(int id) {

        for (int i = 0; i < count; i++) {

            if (products[i].getProductId() == id) {

                System.out.println("\nProduct Found");

                products[i].display();

                return;
            }

        }

        System.out.println("Product Not Found");

    }

}