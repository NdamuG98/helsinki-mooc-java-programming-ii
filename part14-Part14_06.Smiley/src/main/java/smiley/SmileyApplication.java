package smiley;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

import javafx.scene.shape.Rectangle;

public class SmileyApplication extends Application  {

    @Override
    public void start(Stage window) {
        
        BorderPane layout = new BorderPane();
        
        Canvas smileyCanvas = new Canvas(640, 480);
        GraphicsContext drawer = smileyCanvas.getGraphicsContext2D();
        layout.setCenter(smileyCanvas);
        
        
           
        drawer.fillRect(200.0, 50.0, 45.0, 45.0);   // Left eye
        drawer.fillRect(320.0, 50.0, 45.0, 45.0);   // Right eye
        
        
        drawer.fillRect(135.0, 200.0, 45.0, 45.0);   // Left bottom lip
        drawer.fillRect(400.0, 200.0, 45.0, 45.0);   // Right bottom lip
        
        drawer.fillRect(180.0, 245.0, 220.0, 45.0);   // center lip part
        
        
        
        
        Scene scene = new Scene(layout);
        window.setScene(scene);
        window.show();
        
    }
    
    
    public static void main(String[] args) {
        launch(SmileyApplication.class);
    }

}
