package Algorithm_Data_Structure.exercise1_inventory;

import java.util.HashMap;
import java.util.Map;

public class InventoryManager {

    private Map<Integer, Product> inventory = new HashMap<>();

    public void addProduct(Product product) {
        inventory.put(product.getProductId(), product);
        System.out.println("Product Added Successfully\n");
    }

    public void updateProduct(int id, String name, int quantity, double price) {

        Product product = inventory.get(id);

        if (product != null) {
            product.setProductName(name);
            product.setQuantity(quantity);
            product.setPrice(price);

            System.out.println("Product Updated Successfully\n");
        } else {
            System.out.println("Product Not Found\n");
        }

    }

    public void deleteProduct(int id) {

        if (inventory.remove(id) != null) {
            System.out.println("Product Deleted Successfully\n");
        } else {
            System.out.println("Product Not Found\n");
        }

    }

    public void displayProducts() {

        System.out.println("========= INVENTORY =========");

        if (inventory.isEmpty()) {
            System.out.println("Inventory Empty");
            return;
        }

        for (Product product : inventory.values()) {
            System.out.println(product);
        }

    }

}