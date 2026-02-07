
import java.util.ArrayList;

public class OneItemBox extends Box {
    private ArrayList<Item> box;
    
    public OneItemBox() {
        this.box = new ArrayList<>();
    }
    
    public boolean isInBox(Item item) {
        return this.box.contains(item);
    }
    
    public void add(Item item){
        if(this.box.size() != 0 ) {
            return;
        }
        this.box.add(item);
    }
    
}
