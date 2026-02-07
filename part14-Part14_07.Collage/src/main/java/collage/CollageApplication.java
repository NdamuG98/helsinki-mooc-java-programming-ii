package collage;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class CollageApplication extends Application {
    
    @Override
    public void start(Stage stage) {

        Image sourceImage = new Image("file:monalisa.png");
        PixelReader imageReader = sourceImage.getPixelReader();

        int width = (int) sourceImage.getWidth();
        int height = (int) sourceImage.getHeight();

        WritableImage collage = new WritableImage(width, height);
        
        
        createImage(imageReader, (int) width, (int) height, collage, 0, 0);
        createImage(imageReader, (int) width, (int) height, collage,
                (int) width / 2, 0);
        createImage(imageReader, (int) width, (int) height, 
                collage, 0, (int) height / 2);
        createImage(imageReader, (int) width, (int) height, collage, 
                (int) width / 2, (int) height / 2);

        ImageView imageView = new ImageView(collage);

        Pane pane = new Pane(imageView);
        stage.setScene(new Scene(pane));
        stage.show();
    }

    
    public void createImage(PixelReader imageReader, int origWidth,
            int origHeight, WritableImage newImage, int x0, int y0) {

        PixelWriter imageWriter = newImage.getPixelWriter();

        int scaledWidth = origWidth / 2;
        int scaledHeight = origHeight / 2;

        for (int y = 0; y < scaledHeight; y++) {
            for (int x = 0; x < scaledWidth; x++) {

                Color color = imageReader.getColor(x * 2, y * 2);

                Color newColor = new Color(
                        1 - color.getRed(),
                        1 - color.getGreen(),
                        1 - color.getBlue(),
                        color.getOpacity()
                );


                imageWriter.setColor(x + x0, y + y0, newColor   );
            }
        }
    }


    public static void main(String[] args) {
        launch(args);
    }

}
