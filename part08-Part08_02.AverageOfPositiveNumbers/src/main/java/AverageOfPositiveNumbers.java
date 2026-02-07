
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // variables used to calculate the average
        int sum =0;
        int count=0;
        
        // the input block
        while (true) {
            
            String input = scanner.nextLine();
            int number = Integer.valueOf(input);
            
            if (number == 0) {
                break;
            }
            
            if (number > 0) {
                count++;
                sum += number;
                continue;
            }
            
        }
        
        if (count == 0) {
            System.out.println("Cannot calculate the average");
        }
        
        double average = 1.0 * sum / count;
        System.out.println(average);

    }
}
