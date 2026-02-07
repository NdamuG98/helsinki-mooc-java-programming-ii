
import java.util.ArrayList;

public class MisplacingBox extends Box {
    private ArrayList<Item> items;
    
    public MisplacingBox() {
        this.items = new ArrayList<>();
    }
    
    public boolean isInBox(Item item) {
        return false;
    }
    
    public void add(Item item) {
        this.items.add(item);
    }
}
