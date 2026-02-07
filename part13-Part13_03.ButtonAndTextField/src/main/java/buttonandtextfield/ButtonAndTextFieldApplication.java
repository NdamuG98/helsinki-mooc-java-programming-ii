package buttonandtextfield;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class ButtonAndTextFieldApplication extends Application {

    
    public void start (Stage window) {
        TextField textField = new TextField("Enter some text: ");
        Button button = new Button("A button");
        
        FlowPane componentGroup = new FlowPane();
        componentGroup.getChildren().add(textField);
        componentGroup.getChildren().add(button);
        
        Scene view = new Scene(componentGroup);
        
        window.setScene(view);
        window.show();
    }

    
    public static void main(String[] args) {
        launch(ButtonAndTextFieldApplication.class);
    }
}
