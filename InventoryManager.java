
import java.util.ArrayList;

public class InventoryManager extends InventoryOperations {

    private ArrayList<Product> products;
    private ArrayList<Warehouse> warehouses;

    public InventoryManager() {
        products = FileManager.loadProducts();
        warehouses = FileManager.loadWarehouses();
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public ArrayList<Warehouse> getWarehouses() {
        return warehouses;
    }

    private Product findProduct(String id) {
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    private boolean warehouseExists(String id) {
        for (Warehouse w : warehouses) {
            if (w.getWarehouseId().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void addProduct(Product product) {

        if (findProduct(product.getId()) != null) {
            System.out.println("Product ID already exists!");
            return;
        }

        if (!warehouseExists(product.getWarehouseId())) {
            System.out.println("Warehouse not found!");
            return;
        }

        if (product.getPrice() < 0 || product.getQuantity() < 0) {
            System.out.println("Invalid price or quantity!");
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
            id, name, category, price, quantity, warehouseId
        );

        addProduct(product);
    }

    @Override
    public void viewProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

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

    @Override
    public void searchProduct(String id) {

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
        } else {
            System.out.println("Product Found:");
            p.displayProduct();
        }
    }

    @Override
    public void updateProduct(String id) {

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        java.util.Scanner sc =
                new java.util.Scanner(System.in);

        System.out.print("Enter new product name: ");
        p.setName(sc.nextLine());

        System.out.print("Enter new category: ");
        p.setCategory(sc.nextLine());

        System.out.print("Enter new price: ");
        double price = sc.nextDouble();

        System.out.print("Enter new quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        if (price < 0 || quantity < 0) {
            System.out.println("Invalid values. Update cancelled.");
            return;
        }

        System.out.print("Enter warehouse ID: ");
        String warehouseId = sc.nextLine();

        if (!warehouseExists(warehouseId)) {
            System.out.println("Warehouse not found. Update cancelled.");
            return;
        }

        p.setPrice(price);
        p.setQuantity(quantity);
        p.setWarehouseId(warehouseId);

        FileManager.saveProducts(products);

        System.out.println("Product updated successfully!");
    }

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

    @Override
    public void stockIn(String id, int quantity) {

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Enter a positive quantity!");
            return;
        }

        p.setQuantity(p.getQuantity() + quantity);

        FileManager.saveProducts(products);

        System.out.println("Stock added successfully!");
        System.out.println("Updated quantity: " + p.getQuantity());
    }

    @Override
    public void stockOut(String id, int quantity) {

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Enter a positive quantity!");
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

    // Warehouse Management
    public void addWarehouse(Warehouse warehouse) {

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

    public void viewWarehouses() {

        if (warehouses.isEmpty()) {
            System.out.println("No warehouses available.");
            return;
        }

        System.out.println("ID | Warehouse Name | Location");

        for (Warehouse w : warehouses) {
            w.displayWarehouse();
        }
    }

    // Smart Low Stock Alert
    public void lowStockAlert() {

        boolean found = false;

        System.out.println("\nLOW STOCK ALERT (Quantity <= 5)");

        for (Product p : products) {

            if (p.getQuantity() <= 5) {
                p.displayProduct();
                found = true;
            }
        }

        if (!found) {
            System.out.println("All products have sufficient stock.");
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
        System.out.printf("Total Inventory Value: Rs. %.2f%n",
                          totalValue);
        System.out.println("Total Warehouses: " + warehouses.size());
        System.out.println("======================================");
    }
}
