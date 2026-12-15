
import java.util.ArrayList;
import java.util.Scanner;

public class InventoryManager extends InventoryOperations {

    private ArrayList<Product> products;
    private ArrayList<Warehouse> warehouses;

    // Constructor
    public InventoryManager() {
        products = FileManager.loadProducts();
        warehouses = FileManager.loadWarehouses();
    }

    // Getters
    public ArrayList<Product> getProducts() {
        return products;
    }

    public ArrayList<Warehouse> getWarehouses() {
        return warehouses;
    }

    // Find Product
    private Product findProduct(String id) {

        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }

        return null;
    }

    // Check Warehouse
    private boolean warehouseExists(String id) {

        for (Warehouse w : warehouses) {
            if (w.getWarehouseId().equalsIgnoreCase(id)) {
                return true;
            }
        }

        return false;
    }

    // Add Product
    @Override
    public void addProduct(Product product) {

        if (product == null) {
            System.out.println("Invalid product!");
            return;
        }

        if (findProduct(product.getId()) != null) {
            System.out.println("Product ID already exists!");
            return;
        }

        if (product.getName() == null ||
            product.getName().trim().isEmpty() ||
            product.getCategory() == null ||
            product.getCategory().trim().isEmpty()) {

            System.out.println("Product details cannot be empty!");
            return;
        }

        if (product.getPrice() < 0 ||
            product.getQuantity() < 0) {

            System.out.println("Invalid price or quantity!");
            return;
        }

        if (!warehouseExists(product.getWarehouseId())) {
            System.out.println("Warehouse not found!");
            return;
        }

        products.add(product);

        FileManager.saveProducts(products);

        System.out.println("Product added successfully!");
    }

    // Method Overloading
    public void addProduct(String id, String name,
                           String category, double price,
                           int quantity, String warehouseId) {

        Product product = new Product(
            id, name, category, price,
            quantity, warehouseId
        );

        addProduct(product);
    }

    // View All Products
    @Override
    public void viewProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        System.out.println("\n========== PRODUCT LIST ==========");

        System.out.printf(
            "%-10s %-18s %-15s %-12s %-10s %-12s%n",
            "ID", "Name", "Category",
            "Price", "Quantity", "Warehouse"
        );

        System.out.println(
            "-----------------------------------------------------------------------"
        );

        for (Product p : products) {
            p.displayProduct();
        }
    }

    // Search Product
    @Override
    public void searchProduct(String id) {

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
        } else {
            System.out.println("\nProduct Found:");
            p.displayProduct();
        }
    }

    // Update Product
    @Override
    public void updateProduct(String id, Scanner sc) {

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter new product name: ");
        String name = sc.nextLine();

        System.out.print("Enter new category: ");
        String category = sc.nextLine();

        if (name.trim().isEmpty() ||
            category.trim().isEmpty()) {

            System.out.println("Name and category cannot be empty!");
            return;
        }

        double price;
        int quantity;

        try {

            System.out.print("Enter new price: ");
            price = Double.parseDouble(sc.nextLine());

            System.out.print("Enter new quantity: ");
            quantity = Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {

            System.out.println("Please enter valid numeric values!");
            return;
        }

        if (price < 0 || quantity < 0) {
            System.out.println("Invalid price or quantity!");
            return;
        }

        System.out.print("Enter warehouse ID: ");
        String warehouseId = sc.nextLine();

        if (!warehouseExists(warehouseId)) {
            System.out.println("Warehouse not found!");
            return;
        }

        p.setName(name);
        p.setCategory(category);
        p.setPrice(price);
        p.setQuantity(quantity);
        p.setWarehouseId(warehouseId);

        FileManager.saveProducts(products);

        System.out.println("Product updated successfully!");
    }

    // Delete Product
    @Override
    public void deleteProduct(String id) {

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        products.remove(p);

        FileManager.saveProducts(products);

        System.out.println("Product deleted successfully!");
    }

    // Stock In
    @Override
    public void stockIn(String id, int quantity) {

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero!");
            return;
        }

        if (p.getQuantity() > Integer.MAX_VALUE - quantity) {
            System.out.println("Stock quantity limit exceeded!");
            return;
        }

        p.setQuantity(p.getQuantity() + quantity);

        FileManager.saveProducts(products);

        System.out.println("Stock added successfully!");
        System.out.println("Updated quantity: " + p.getQuantity());
    }

    // Stock Out
    @Override
    public void stockOut(String id, int quantity) {

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero!");
            return;
        }

        if (quantity > p.getQuantity()) {
            System.out.println("Insufficient stock!");
            return;
        }

        p.setQuantity(p.getQuantity() - quantity);

        FileManager.saveProducts(products);

        System.out.println("Stock issued successfully!");
        System.out.println("Remaining quantity: " + p.getQuantity());
    }

    // Add Warehouse
    public void addWarehouse(Warehouse warehouse) {

        if (warehouse == null) {
            System.out.println("Invalid warehouse!");
            return;
        }

        if (warehouse.getWarehouseId() == null ||
            warehouse.getWarehouseId().trim().isEmpty() ||
            warehouse.getWarehouseName() == null ||
            warehouse.getWarehouseName().trim().isEmpty() ||
            warehouse.getLocation() == null ||
            warehouse.getLocation().trim().isEmpty()) {

            System.out.println("Warehouse details cannot be empty!");
            return;
        }

        for (Warehouse w : warehouses) {

            if (w.getWarehouseId().equalsIgnoreCase(
                    warehouse.getWarehouseId())) {

                System.out.println("Warehouse ID already exists!");
                return;
            }
        }

        warehouses.add(warehouse);

        FileManager.saveWarehouses(warehouses);

        System.out.println("Warehouse added successfully!");
    }

    // View Warehouses
    public void viewWarehouses() {

        if (warehouses.isEmpty()) {
            System.out.println("No warehouses available!");
            return;
        }

        System.out.println("\n========== WAREHOUSE LIST ==========");

        System.out.println("ID | Warehouse Name | Location");

        for (Warehouse w : warehouses) {
            w.displayWarehouse();
        }
    }

    // Low Stock Alert
    public void lowStockAlert() {

        boolean found = false;

        System.out.println("\n========== LOW STOCK ALERT ==========");
        System.out.println("Products with quantity 5 or less:");

        for (Product p : products) {

            if (p.getQuantity() <= 5) {

                p.displayProduct();

                found = true;
            }
        }

        if (!found) {
            System.out.println("All products have sufficient stock!");
        }
    }

    // Inventory Report
    public void inventoryReport() {

        int totalProducts = products.size();

        int totalQuantity = 0;

        double totalValue = 0;

        for (Product p : products) {

            totalQuantity += p.getQuantity();

            totalValue +=
                p.getPrice() * p.getQuantity();
        }

        System.out.println("\n========== INVENTORY REPORT ==========");

        System.out.println("Total Product Types: " + totalProducts);

        System.out.println("Total Stock Quantity: " + totalQuantity);

        System.out.printf(
            "Total Inventory Value: Rs. %.2f%n",
            totalValue
        );

        System.out.println(
            "Total Warehouses: " + warehouses.size()
        );

        System.out.println("======================================");
    }
}
