package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.Window;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


public class MultipleViews extends Application {
    
    public void start(Stage window) {
        BorderPane firstView = new BorderPane();
        VBox secondView = new VBox();
        GridPane thirdView = new GridPane();
        
        Label firstText = new Label("First view!");
        Button firstButton = new Button("To the second view");
        
        Label secondText = new Label("Second view!");
        Button secondButton = new Button("To the third view");
        
        Label thirdText = new Label("Third view!");
        Button thirdButton = new Button("To the first view!");
        
        // first view components
        firstView.setTop(firstText);
        firstView.setCenter(firstButton);
        
        // second view components
        secondView.getChildren().addAll(secondButton, secondText);
        
        // third view componentsd
        thirdView.add(thirdText, 0, 0);
        thirdView.add(thirdButton, 1, 1);
        
        Scene scene_1 = new Scene(firstView);
        Scene scene_2 = new Scene(secondView);
        Scene scene_3 = new Scene(thirdView);
        
        firstButton.setOnAction((event_1) -> {
            window.setScene(scene_2);
        });
        
        secondButton.setOnAction((event_2) -> {
            window.setScene(scene_3);
        });
        
        thirdButton.setOnAction((event_3) -> {
        window.setScene(scene_1);
        });
        
        window.setScene(scene_1);
        window.show();
    }

    public static void main(String[] args) {
        launch(MultipleViews.class);
    }
}
 