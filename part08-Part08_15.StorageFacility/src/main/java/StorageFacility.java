
import java.util.ArrayList;
import java.util.HashMap;
public class StorageFacility {
    
    private HashMap<String, ArrayList<String>> storageUnits;
    
    public StorageFacility() {
        this.storageUnits = new HashMap<>();
    }
    
    public void add(String unit, String item) {
        this.storageUnits.putIfAbsent(unit, new ArrayList<>());
        
        this.storageUnits.get(unit).add(item);
    }
    
    public ArrayList<String> contents(String storageUnit) {
        ArrayList storageUnitItems = this.storageUnits.get(storageUnit);
        
        if (storageUnitItems == null) {
            return new ArrayList<>();
        }
        
        return this.storageUnits.get(storageUnit);
    }
    
    public void remove (String storageUnit, String item) {
        this.storageUnits.get(storageUnit).remove(item);
        
        if (this.storageUnits.get(storageUnit).isEmpty()) {
            this.storageUnits.remove(storageUnit);
        }
    }
    
    public ArrayList<String> storageUnits() {
        ArrayList<String> nonEmptyUnits = new ArrayList<>();
        
        for (String unit: this.storageUnits.keySet()) {
            if(this.storageUnits.get(unit).isEmpty()) {
                continue;
            }
            
            nonEmptyUnits.add(unit);
        }
        
        return nonEmptyUnits;
    }
}
