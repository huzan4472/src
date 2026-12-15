
public class Warehouse {

    private String warehouseId;
    private String warehouseName;
    private String location;

    public Warehouse(String warehouseId,
                     String warehouseName, String location) {

        this.warehouseId = warehouseId;
        this.warehouseName = warehouseName;
        this.location = location;
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public String getLocation() {
        return location;
    }

    public void displayWarehouse() {
        System.out.println(
            warehouseId + " | " +
            warehouseName + " | " + location
        );
    }
}
