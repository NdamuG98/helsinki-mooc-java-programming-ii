package textstatistics;

import java.util.Arrays;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;


public class TextStatisticsApplication extends Application {
    public void start(Stage window) {
        BorderPane layout = new BorderPane();
        TextArea userInput = new TextArea();
        Label lettersCount = new Label("Letters: 0");
        Label wordsCount   = new Label("Words: 0");
        Label longestWord = new Label("The longest word is: 0");
        
        
        
        HBox horizBox = new HBox();
        horizBox.setSpacing(10);
        horizBox.getChildren().addAll(lettersCount, wordsCount, longestWord);
        
        userInput.textProperty().addListener((change, oldValue, newValue) -> {
            
//            userInput.setText(newValue);
            
            int characters = newValue.length();
            String[] parts = newValue.split(" ");
            int wordCount = parts.length;
            String longest = Arrays.stream(parts)
                    .sorted((s1, s2) -> s2.length() - s1.length())
                    .findFirst()
                    .get();

            lettersCount.setText("Letters: " + characters);
            wordsCount.setText("Words: " + wordCount);
            longestWord.setText("The longest word is: " + longest);          
        });

        layout.setCenter(userInput);
        layout.setBottom(horizBox);
        Scene view = new Scene(layout);
        window.setScene(view);
        window.show();
    }

    public static void main(String[] args) {
        launch(TextStatisticsApplication.class);
    }

}
