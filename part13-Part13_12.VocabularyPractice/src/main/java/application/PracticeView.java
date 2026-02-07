
package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;


public class PracticeView {
    private Dictionary dictionary;
    private String word;
    
    public PracticeView(Dictionary dictionary) {
        this.dictionary = dictionary;
        this.word = this.dictionary.getRandomWord();
    }
    
    public Parent getView() {
    GridPane layout = new GridPane();
    
    Label wordInstruction = new Label("Translate word: '" + this.word + "'");
    TextField translationField = new TextField("");
    
    layout.setAlignment(Pos.CENTER);
    layout.setVgap(10);
    layout.setHgap(10);
    layout.setPadding(new Insets(10, 10, 10, 10));
    
    Button checkTranslation = new Button("Check");
    Label feedback = new Label("");
    
    layout.add(wordInstruction, 0, 0);
    layout.add(translationField, 0, 1);
    layout.add(checkTranslation, 0, 2);
    layout.add(feedback, 0, 3);
    
    checkTranslation.setOnMouseClicked((event) -> {
        String translation = translationField.getText();
        
        if (translation.equals(this.dictionary.get(this.word))) {
            feedback.setText("Correct!");
        } else {
            feedback.setText("Incorrect! Correct translation: " + 
                    this.dictionary.get(this.word));
        }
        
        this.word = this.dictionary.getRandomWord();
        wordInstruction.setText("Translate the word '" + this.word + "'");
        
        translationField.clear();        
    });
    
    return layout;
    }
}
