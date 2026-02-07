package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

// END SOLUTION
public class VocabularyPracticeApplication extends Application  {
    private Dictionary dictionary;
    
    public void init() throws Exception {
        this.dictionary = new Dictionary();
    }
    
    public void start(Stage stage) throws Exception {
        PracticeView practice = new PracticeView(this.dictionary);
        InputView input = new InputView(this.dictionary);
        
        BorderPane layout = new BorderPane();
        
        HBox menu = new HBox();
        menu.setPadding(new Insets(20, 20, 20, 20));
        menu.setSpacing(10);
        
        Button practiceButton = new Button("Practice");
        Button enterWordsButton = new Button("Enter words");
        
        menu.getChildren().addAll(enterWordsButton, practiceButton);
        layout.setTop(menu);
        
        enterWordsButton.setOnMouseClicked((event -> 
                layout.setCenter(input.getView())));
        practiceButton.setOnMouseClicked((event -> 
                layout.setCenter(practice.getView())));
       
        
        layout.setCenter(input.getView());
        
        Scene view = new Scene(layout, 400, 300);
        
        stage.setScene(view);
        stage.show();
    }

    public static void main(String[] args) {
        launch(VocabularyPracticeApplication.class);
    }
}
