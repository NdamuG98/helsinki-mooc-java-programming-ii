package textstatistics;

import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class TextStatisticsApplication extends Application {

    public void start(Stage window) {
        BorderPane layout = new BorderPane();
        
        HBox horizBox = new HBox();
        horizBox.setSpacing(10);
        
        horizBox.getChildren().add(new Label("Letters: 0"));
        horizBox.getChildren().add(new Label("Words: 0"));
        horizBox.getChildren().add(new Label("The longest word is:"));
        
        layout.setCenter(new TextArea());
        layout.setBottom(horizBox);
        
        Scene view = new Scene(layout);
        
        window.setScene(view);
        window.show();
    }

    public static void main(String[] args) {
        launch(TextStatisticsApplication.class);
    }
}
