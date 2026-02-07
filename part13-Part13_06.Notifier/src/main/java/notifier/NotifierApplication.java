package notifier;

import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class NotifierApplication extends Application {

    public void start(Stage window) {
        TextField textComponent = new TextField();
        Button updateButton = new Button("Update");
        Label labelComponent = new Label();
        
        updateButton.setOnAction((event) -> {
            labelComponent.setText(textComponent.getText());
        });
        
        VBox componentGroup = new VBox();
        componentGroup.getChildren().addAll(textComponent, updateButton, 
                labelComponent);
        
        Scene scene = new Scene(componentGroup);
        
        window.setScene(scene);
        window.show();
    }

    public static void main(String[] args) {
        launch(NotifierApplication.class);
    }
}
