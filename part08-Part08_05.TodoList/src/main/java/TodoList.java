import java.util.ArrayList;

public class TodoList {
    private ArrayList<String> list;
    
    public TodoList() {
        this.list = new ArrayList<>();
    }
    
    public void add(String task) {
        this.list.add(task);
        return;
    }
    
    public void print() {
        int idx = 0;
        for (String task: this.list) {
            idx++;
            System.out.println(idx + ": " + task);
        }
    }
    
    public void remove(int number) {
        this.list.remove(number - 1);
        return;
    }
}
