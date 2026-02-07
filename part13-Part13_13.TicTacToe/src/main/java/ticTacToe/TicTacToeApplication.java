package ticTacToe;


import javafx.application.Application;

import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.geometry.Insets;
import javafx.scene.text.Font;


public class TicTacToeApplication extends Application  {
    private Logic gameLogic;
    private static final int SIZE = 3;
    
    public void start(Stage window) {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(20, 20, 20, 20));
        GridPane buttonGrid = new GridPane();
        buttonGrid.setHgap(10);
        buttonGrid.setVgap(10);
        
        
        Label turnInfo = new Label("Turn: X");
        
        Button[][] buttons = new Button[this.SIZE][this.SIZE];
        this.gameLogic = new Logic(this.SIZE);
        
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                Button button = new Button("");
                button.setFont(Font.font("Monospaced", 40));
                button.setPrefSize(100, 100);

                buttons[row][col] = button;
                buttonGrid.add(button, col, row);
                int r = row;
                int c = col;
                button.setOnAction(e -> {
                    
                    boolean move = this.gameLogic.playMove(r, c);
                    if (!move) {
                        return;
                    }
                    button.setText(this.gameLogic.getPlayerTurn());                    
                    
                    if (this.gameLogic.hasWon()) {
                        turnInfo.setText("The end!");
                        return;
                    } else {                   
                        this.gameLogic.updatePlayerTurn();
                        turnInfo.setText("Turn: " + 
                                this.gameLogic.getPlayerTurn());
                        
                    }             

                });
            }
        }      
        
        layout.setTop(turnInfo);
        layout.setCenter(buttonGrid);
        
        Scene scene = new Scene(layout);
        
        window.setScene(scene);
        window.show();        
       
    }
    
    
    public static void main(String[] args) {
        launch(TicTacToeApplication.class);
    }
}
