
import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String PRODUCT_FILE =
            "data/products.txt";

    private static final String WAREHOUSE_FILE =
            "data/warehouses.txt";

    public static void saveProducts(ArrayList<Product> products) {

        new File("data").mkdirs();

        try (PrintWriter writer =
             new PrintWriter(new FileWriter(PRODUCT_FILE))) {

            for (Product p : products) {
                writer.println(
                    p.getId() + "|" +
                    p.getName() + "|" +
                    p.getCategory() + "|" +
                    p.getPrice() + "|" +
                    p.getQuantity() + "|" +
                    p.getWarehouseId()
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving products.");
        }
    }

    public static ArrayList<Product> loadProducts() {

        ArrayList<Product> products = new ArrayList<>();

        File file = new File(PRODUCT_FILE);

        if (!file.exists()) {
            return products;
        }

        try (BufferedReader reader =
             new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 6) {
                    try {
                        products.add(new Product(
                            data[0], data[1], data[2],
                            Double.parseDouble(data[3]),
                            Integer.parseInt(data[4]),
                            data[5]
                        ));
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid product record skipped.");
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading products.");
        }

        return products;
    }

    public static void saveWarehouses(
            ArrayList<Warehouse> warehouses) {

        new File("data").mkdirs();

        try (PrintWriter writer =
             new PrintWriter(new FileWriter(WAREHOUSE_FILE))) {

            for (Warehouse w : warehouses) {
                writer.println(
                    w.getWarehouseId() + "|" +
                    w.getWarehouseName() + "|" +
                    w.getLocation()
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving warehouses.");
        }
    }

    public static ArrayList<Warehouse> loadWarehouses() {

        ArrayList<Warehouse> warehouses = new ArrayList<>();

        File file = new File(WAREHOUSE_FILE);

        if (!file.exists()) {
            return warehouses;
        }

        try (BufferedReader reader =
             new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 3) {
                    warehouses.add(new Warehouse(
                        data[0], data[1], data[2]
                    ));
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading warehouses.");
        }

        return warehouses;
    }
}
