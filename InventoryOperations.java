
public abstract class InventoryOperations {

    public abstract void addProduct(Product product);

    public abstract void viewProducts();

    public abstract void searchProduct(String id);

    public abstract void updateProduct(String id);

    public abstract void deleteProduct(String id);

    public abstract void stockIn(String id, int quantity);

    public abstract void stockOut(String id, int quantity);
}
public abstract void updateProduct(String id,
                                   java.util.Scanner sc);
