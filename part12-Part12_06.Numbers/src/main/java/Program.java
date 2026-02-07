import java.util.Random;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many numbers should be printed?");
        int numNumbers = Integer.valueOf(scanner.nextLine());
        Random random = new Random();
        for (int i = 0; i < numNumbers; i++) {
            System.out.println(random.nextInt(11));
        }
    }  
}

