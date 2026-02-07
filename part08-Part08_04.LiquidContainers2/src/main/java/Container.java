public class Container {
    private int amount;
    
    public Container() {
        this.amount = 0;
    }
    
    public void add(int amount) {
        if (amount < 0) {
        return;
        }
        
        this.amount += amount;
        
        if (this.amount > 100) {
            this.amount = 100;
            return;
        }
        
        return;
    }
    
    public void remove(int amount) {
        this.amount -= amount;
        if(this.amount < 0) {
            this.amount = 0;
            return;
        }
        return;
    }
    
    public int contains(){
        return this.amount;
    }
    public String toString() {
        return this.amount + "/100";
    }
 }
