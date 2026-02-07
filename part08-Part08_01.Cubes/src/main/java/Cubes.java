
import java.util.Scanner;

public class Cubes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // reading input
        while (true) {
            String input = scanner.nextLine();
            
            // exiting the program if "end" is entered
            if (input.equals("end")) {
                return;
            }
            
            int number = Integer.valueOf(input);
            System.out.println(number*number*number);
        }

    }
}
