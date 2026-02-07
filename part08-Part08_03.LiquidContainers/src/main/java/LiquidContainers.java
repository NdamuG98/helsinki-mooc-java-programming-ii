
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        Container first = new Container("first");
        Container second = new Container("second");
        
        while (true) {
            
            System.out.println("First: " + first);
            System.out.println("Second: " + second);
            
            String input = scan.nextLine();
            System.out.println("");
            if (input.equals("quit")) {
                break;
            }
            
            String[] commandParts = input.split(" ");
            String command = commandParts[0];
            int amount = Integer.valueOf(commandParts[1]);
            
            if (amount < 0) {
                continue;
            }
            if (command.equals("add")) {
                first.add(amount);
                continue;
            }
            
            if (command.equals("move")) {
                
                if (first.getAmount() >= amount) {
                    second.add(amount);
                    first.remove(amount);
                    continue;
                }
                
                if (first.getAmount() < amount) {
                    second.add(first.getAmount());
                    first.remove(amount);
                }
                
                
                continue;
            }
            
            if (command.equals("remove")) {
                second.remove(amount);
                continue;
            }

        }
    }

}
