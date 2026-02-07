
import java.util.ArrayList;

public class Box implements Packable {
    private ArrayList<Packable> box;
    private double weightCapacity;
    private int numberOfItems;
    
    public Box(double weightCapacity) {
        this.box = new ArrayList<>();
        this.weightCapacity = weightCapacity;
        this.numberOfItems = 0;
    }
    
    public double weight() {
        double weight = 0;
        
        for (Packable item: this.box) {
            weight += item.weight();
        }
        return weight;
    }
    
    public void add(Packable item) {
        if (weight() + item.weight() <= this.weightCapacity) {
            this.box.add(item);
            this.numberOfItems++;
        }
    }
    
    public String toString() {
        return "Box: " + this.numberOfItems + " items, " + "total weight " + 
                weight() + " kg";
    }
}
