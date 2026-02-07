import java.util.ArrayList;

public class Pipe<T> {
    ArrayList<T> values;
    
    public Pipe() {
        this.values = new ArrayList<>();
    }
    
    public void putIntoPipe(T objectToPut) {
        this.values.add(objectToPut);
    }
    
    public T takeFromPipe() {
        if (this.values.isEmpty()) {
        return null;
        }
        T objectTaken = this.values.get(0);
        this.values.remove(0);
        return objectTaken;
    }    
    
    public boolean isInPipe() {
        if (this.values.isEmpty()) {
            return false;
        }
        return true;
    }
    
}
