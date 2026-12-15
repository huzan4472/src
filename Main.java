
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static String readText(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount!");
            }
        }
    }

    public static void main(String[] args) {

        Admin admin = new Admin("admin", "admin123");

        InventoryManager manager = new InventoryManager();

        System.out.println("======================================");
        System.out.println(" SMART INVENTORY AND WAREHOUSE SYSTEM");
        System.out.println("======================================");

        System.out.println("\nADMIN LOGIN");

        String username = readText("Enter Username: ");
        String password = readText("Enter Password: ");

        if (!admin.login(username, password)) {
            System.out.println("Invalid Login!");
            sc.close();
            return;
        }

        System.out.println("\nLogin Successful!");
        System.out.println("Welcome " + admin.getRole());

        int choice;

        do {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Stock In");
            System.out.println("7. Stock Out");
            System.out.println("8. Low Stock Alerts");
            System.out.println("9. Add Warehouse");
            System.out.println("10. View Warehouses");
            System.out.println("11. Inventory Report");
            System.out.println("12. Logout");
            System.out.println("===============================");

            choice = readInt("Enter Your Choice: ");

            switch (choice) {

                case 1: {
                    String id = readText("Product ID: ");
                    String name = readText("Product Name: ");
                    String category = readText("Category: ");
                    double price = readDouble("Price: ");
                    int quantity = readInt("Quantity: ");
                    String warehouseId =
                            readText("Warehouse ID: ");

                    manager.addProduct(
                        id, name, category, price,
                        quantity, warehouseId
                    );
                    break;
                }

                case 2:
                    manager.viewProducts();
                    break;

                case 3: {
                    String id = readText("Enter Product ID: ");
                    manager.searchProduct(id);
                    break;
                }

                case 4: {
                    String id = readText("Enter Product ID: ");
                    manager.updateProduct(id, sc);
                    break;
                }

                case 5: {
                    String id = readText("Enter Product ID: ");
                    manager.deleteProduct(id);
                    break;
                }

                case 6: {
                    String id = readText("Enter Product ID: ");
                    int quantity =
                            readInt("Enter Stock Quantity: ");

                    manager.stockIn(id, quantity);
                    break;
                }

                case 7: {
                    String id = readText("Enter Product ID: ");
                    int quantity =
                            readInt("Enter Stock Quantity: ");

                    manager.stockOut(id, quantity);
                    break;
                }

                case 8:
                    manager.lowStockAlert();
                    break;

                case 9: {
                    String id = readText("Warehouse ID: ");
                    String name =
                            readText("Warehouse Name: ");
                    String location =
                            readText("Warehouse Location: ");

                    Warehouse warehouse =
                            new Warehouse(id, name, location);

                    manager.addWarehouse(warehouse);
                    break;
                }

                case 10:
                    manager.viewWarehouses();
                    break;

                case 11:
                    manager.inventoryReport();
                    break;

                case 12:
                    System.out.println("Logged out successfully!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 12);

        System.out.println("Thank you for using our system!");

        sc.close();
    }
}
