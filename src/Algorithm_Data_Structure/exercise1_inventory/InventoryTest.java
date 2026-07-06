package Algorithm_Data_Structure.exercise1_inventory;

public class InventoryTest {

    public static void main(String[] args) {

        InventoryManager manager = new InventoryManager();

        manager.addProduct(new Product(101, "Laptop", 15, 65000));

        manager.addProduct(new Product(102, "Keyboard", 30, 1200));

        manager.addProduct(new Product(103, "Mouse", 50, 700));

        manager.displayProducts();

        manager.updateProduct(102, "Mechanical Keyboard", 25, 2500);

        manager.displayProducts();

        manager.deleteProduct(103);

        manager.displayProducts();

    }

}