
public class Product {

    private String id;
    private String name;
    private String category;
    private double price;
    private int quantity;
    private String warehouseId;

    public Product(String id, String name, String category,
                   double price, int quantity, String warehouseId) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.warehouseId = warehouseId;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public void displayProduct() {
        System.out.printf(
            "%-10s %-18s %-15s %-12.2f %-10d %-12s%n",
            id, name, category, price, quantity, warehouseId
        );
    }
}
