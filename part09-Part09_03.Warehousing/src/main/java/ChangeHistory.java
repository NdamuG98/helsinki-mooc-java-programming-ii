
import java.util.ArrayList;
public class ChangeHistory {
    private ArrayList<Double> warehouseHistory;
    
    public ChangeHistory() {
        this.warehouseHistory = new ArrayList<>();
    }
    
    public void add(double status) {
        this.warehouseHistory.add(status);
    }
    
    public void clear() {
        this.warehouseHistory.clear();
    }
    
    public double maxValue() {
        
        if (this.warehouseHistory.isEmpty()) {
            return 0;
        }
        
        double max = this.warehouseHistory.get(0);
        
        for (double history: this.warehouseHistory) {
            if (history > max) {
                max = history;
            }
            
        }
        return max;
    }

    public double minValue() {
        
        if (this.warehouseHistory.isEmpty()) {
            return 0;
        }
        
        double min = this.warehouseHistory.get(0);
        
        for (double history: this.warehouseHistory) {
            if (history <= min) {
                min = history;
            }
            
        }
        return min;
    }

    public double average() {
        
        double sum = 0;
        int count  = 0;
        
        for (double history: this.warehouseHistory) {
            sum += history;
            count++;
        }
        
        return 1.0 * sum / count;
    }   
            
    public String toString() {
        return this.warehouseHistory.toString();
    }
}
