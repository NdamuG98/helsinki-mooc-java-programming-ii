package title;

import java.util.Scanner;
import javafx.application.Application;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("What do you want as the title to your application");
        String userTitle = scanner.nextLine();
        
        Application.launch(UserTitle.class,
                "--title="+userTitle);
    }

}
