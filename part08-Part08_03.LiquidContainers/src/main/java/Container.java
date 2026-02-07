public class Container {
    private String name;
    private int amount;
    
    public Container(String name) {
        this.name = name;
        this.amount = 0;
    }
    
    public void add(int amount) {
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
    
    public int getAmount(){
        return this.amount;
    }
    public String toString() {
        return this.amount + "/100";
    }
 }
