package inventory;

public class InventoryTest {

    public static void main(String[] args) {

        InventoryManager manager = new InventoryManager();

        manager.addProduct(new Product(101, "Laptop", 10, 65000));

        manager.addProduct(new Product(102, "Mouse", 25, 500));

        manager.addProduct(new Product(103, "Keyboard", 15, 1200));

        manager.displayProducts();

        manager.searchProduct(102);

    }

}