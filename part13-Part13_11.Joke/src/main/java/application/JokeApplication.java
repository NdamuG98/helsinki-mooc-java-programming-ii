package application;

import javafx.application.Application; 

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.Scene;

        


public class JokeApplication extends Application {

    public void start (Stage window) {
        // 1. What is the main layout
        BorderPane layout = new BorderPane();
        
        // Menu for the buttons // main layout
        HBox menu = new HBox();
        menu.setPadding(new Insets(20, 20, 20, 20));
        menu.setSpacing(10);
        
        Button joke = new Button("Joke");
        Button answer = new Button("Answer");
        Button explanation = new Button("Explanation");
        
        menu.getChildren().addAll(joke, answer, explanation);   
        
        layout.setTop(menu);
        
        StackPane jokeText = createView("What do you call a bear with no "
                + "teeth?");
        StackPane answerText = createView("A gummy bear.");
        StackPane explanationText = createView("No teeth means a mouthfull of"
                + "just gums. Bear + plenty gums = Gummy Bear");
        
        joke.setOnAction((event) -> layout.setCenter(jokeText));
        answer.setOnAction((event) -> layout.setCenter(answerText));
        explanation.setOnAction((event) -> layout.setCenter(explanationText));
        
        layout.setCenter(jokeText);
        
        Scene scene = new Scene(layout);
        
        window.setScene(scene);
        window.show();
        
    }
    
    private StackPane createView(String text) {
        
        StackPane layout = new StackPane();
        layout.setPrefSize(300, 180);
        layout.getChildren().add(new Label(text));
        layout.setAlignment(Pos.CENTER);
        
        return layout;
    }

    public static void main(String[] args) {
        launch(JokeApplication.class);
    }
}
