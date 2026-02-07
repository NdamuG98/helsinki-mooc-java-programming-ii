
import java.util.ArrayList;
import java.util.Scanner;

public class PrintingUserInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> userInputs = new ArrayList<>();
        
        while (true) {
            String input = scanner.nextLine();
            
            if (input.isBlank()) {
                break;
            }
            userInputs.add(input);
        }
        
        userInputs.stream().forEach(s -> System.out.println(s));

    }
}
