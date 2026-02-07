
import java.util.Scanner;

public class UserInterface {
    private TodoList list;
    private Scanner scanner;
    
    public UserInterface(TodoList list, Scanner scanner) {
        this.list = list;
        this.scanner = scanner;
    }
    
    public void start() {
        while (true) {
            System.out.println("Command: ");
            String command = this.scanner.nextLine();
            
            if (command.equals("add")) {
                System.out.println("To add: ");
                String task = this.scanner.nextLine();
                this.list.add(task);
                continue;
            }
            
            if (command.equals("list")) {
                this.list.print();
                continue;
            }
            
            if (command.equals("remove")) {
                System.out.println("Which one is removed? ");
                String removedItem = this.scanner.nextLine();
                int removedIdx = Integer.valueOf(removedItem);
                this.list.remove(removedIdx);
                continue;
            }
            
            if (command.equals("stop")) {
                return;
            }
        }
    }
}
