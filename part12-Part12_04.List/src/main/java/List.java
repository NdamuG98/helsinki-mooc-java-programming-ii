

public class List <Type> {
    private Type[] list;
    private int lastIndex;
    
    public List() {
        this.list = (Type[]) new Object[10];
    }
    
    public void add(Type toAdd) {
        if (this.lastIndex >= this.list.length) {
            this.grow();
        }    
        
        this.list[this.lastIndex] = toAdd;
        this.lastIndex++;
    }
    
    public void grow() {
        Type[] newList = (Type[]) new Object[this.lastIndex + 
                    this.lastIndex/2];
            for (int i = 0; i < this.list.length; i++) {
                newList[i] = this.list[i];
            }
            this.list = newList;
    }
    
    public boolean contains(Type value) {
        return this.indexOfValue(value) >= 0;
    }
    
    public int indexOfValue(Type value) {      
        for (int i = 0; i < this.list.length; i++) {
            if (this.list[i].equals(value)) {
                return i;
            }
        }
        return -1;
    }
    
    public void remove(Type value) {
        int valueIndex = indexOfValue(value);
        
        if (valueIndex < 0) {
            return;
        }
        
        this.moveLeft(valueIndex);
        this.lastIndex--;
    }
    
    public void moveLeft(int fromIndex) {
        for (int i = fromIndex; i < this.lastIndex - 1; i++) {
            this.list[i] = this.list[i + 1];
        }
    }
    
    public Type value(int index) {
        if (index < 0 || index >= this.lastIndex) {
            throw new ArrayIndexOutOfBoundsException("Index " + index +
                    " outside" + "of [0, ]" + this.lastIndex + "]");
        }
        
        return this.list[index];
    }
    
    
    
    
}
