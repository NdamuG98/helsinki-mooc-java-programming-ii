
import java.util.ArrayList;
public class BoxWithMaxWeight extends Box {
    private int maxWeight;
    private ArrayList<Item> items;
    
    public BoxWithMaxWeight(int capcity) {
        this.items = new ArrayList<>();
        this.maxWeight = capcity;
    }
    
    public boolean isInBox (Item item) {
        return this.items.contains(item);
    }
    
    public void add(Item item) {
        if(item.getWeight() + this.totalWeight() > this.maxWeight) {
            return;
        }
        
        if(items.contains(item)) {
            return;
        }
        items.add(item);
    }
    
    public int totalWeight() {
        int totalWeight = 0;
        for(Item item: this.items) {
            totalWeight += item.getWeight();
        }
        
        return totalWeight;
    }
}
