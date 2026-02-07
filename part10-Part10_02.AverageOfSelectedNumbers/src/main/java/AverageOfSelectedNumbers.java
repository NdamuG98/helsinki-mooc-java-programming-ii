
import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfSelectedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // toteuta ohjelmasi tänne
        ArrayList<String> userInputs = new ArrayList();
        
        while(true) {
            
            String input = scanner.nextLine();
            
            if(input.equals("end")) {
                break;
            }
            
            userInputs.add(input);
        }
        
        System.out.println("Print the average of the negative or the positive"
                + "numbers?(n/p)");
        
        String numberFilter = scanner.nextLine();
        
        if (numberFilter.equals("p")) {
            double average = userInputs.stream()
                    .mapToInt(s ->Integer.valueOf(s))
                    .filter(s -> s>0)
                    .average()
                    .getAsDouble();
            System.out.println("Average of positive numbers: " + average);
            
        } else if(numberFilter.equals("n")) {
            double average = userInputs.stream()
                    .mapToInt(s ->Integer.valueOf(s))
                    .filter(s -> s < 0)
                    .average()
                    .getAsDouble();            
            System.out.println("Average of negative numbers: " + average);
        }
    }
}
