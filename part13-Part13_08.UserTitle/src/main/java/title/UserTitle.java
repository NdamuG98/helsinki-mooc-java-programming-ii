package title;
import javafx.application.Application;
import javafx.application.Application.Parameters; 
import javafx.stage.Stage;


public class UserTitle extends Application {
    
    public void start(Stage window) {
        Parameters params = getParameters();
        String windowTitle = params.getNamed().get("title");
        
        window.setTitle(windowTitle);
        window.show();
    }
}
