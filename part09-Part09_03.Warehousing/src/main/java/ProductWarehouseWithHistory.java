

public class ProductWarehouseWithHistory extends ProductWarehouse {
    private ChangeHistory warehouseHistory;
    
    public ProductWarehouseWithHistory(String productName, double capacity,
            double initialBalance) {
        super(productName, capacity);
        super.addToWarehouse(initialBalance);
        this.warehouseHistory = new ChangeHistory();
        this.warehouseHistory.add(initialBalance);
//        super.s
        
    }
    
    public String history() {
        return this.warehouseHistory.toString();
    }
    
    public void addToWarehouse(double amount) {
        super.addToWarehouse(amount);
        this.warehouseHistory.add(super.getBalance());
    }

    public double takeFromWarehouse(double amount) {
        double amountAvailable = super.takeFromWarehouse(amount);
        this.warehouseHistory.add(super.getBalance());
        return amountAvailable;
    }
    
    public void printAnalysis() {
        System.out.println("Product: " + super.getName());
        System.out.println("History: " + this.history());
        System.out.println("Largest amount of product: " 
                + this.warehouseHistory.maxValue());
        System.out.println("Smallest amount of product: " + 
                this.warehouseHistory.minValue());
        System.out.println("Average: " + this.warehouseHistory.average());
    }
}
