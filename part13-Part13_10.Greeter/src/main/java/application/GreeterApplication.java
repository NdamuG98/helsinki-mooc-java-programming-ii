package application;

import javafx.application.Application;

import javafx.scene.control.Button;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.control.TextField;


import javafx.stage.Stage;



public class GreeterApplication extends Application {

    public void start(Stage window) {
        // 1. A text field used to ask for the user's name
        Label instruction = new Label("Enter your name and start");
        TextField nameInput = new TextField();
        Button startButton = new Button("Start");
        Label welcomeMessage = new Label("  ");
        
        GridPane startLayout = new GridPane();
        startLayout.add(instruction, 0, 0);
        startLayout.add(nameInput, 0, 1);
        startLayout.add(startButton, 0, 2);
        
        startLayout.setPrefSize(300, 180);
        startLayout.setAlignment(Pos.CENTER);
        startLayout.setVgap(10);
        startLayout.setHgap(10);
        startLayout.setPadding(new Insets(20, 20, 20, 20));

        
        Scene userNameView = new Scene(startLayout);
        
        
        startButton.setOnAction((event) -> {
            
            String userName = nameInput.getText().trim();        
            String welcomeText = "Welcome " + userName + "!";

            welcomeMessage.setText(welcomeText);

            // 2. A label showing the user's greeting
            StackPane welcomeLayout = new StackPane();

            welcomeLayout.setPrefSize(300, 180);
            welcomeLayout.getChildren().add(welcomeMessage);
            welcomeLayout.setAlignment(Pos.CENTER);
            
            Scene welcomeView = new Scene(welcomeLayout);
            window.setScene(welcomeView);
        });
        
        window.setScene(userNameView);
        window.show();
        
    }

    public static void main(String[] args) {
        launch(GreeterApplication.class);
    }
}
