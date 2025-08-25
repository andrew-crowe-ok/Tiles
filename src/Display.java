import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.awt.*;

public class Display extends Application {
    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Canvas Drawing Demo");

        Canvas canvas = new Canvas(300,200);

        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.BLUE);
        gc.fillRect(75,50,150,100);
        gc.setFill(Color.OLIVEDRAB);
        gc.setStroke(Color.ORANGE);
        gc.setLineWidth(5);
        gc.strokeOval(100,60,30,50);
        gc.fillOval(150,60,30,50);
        gc.strokeLine(115,130,160,140);


        primaryStage.setScene(new Scene(new StackPane(canvas)));
        primaryStage.show();
    }
}
