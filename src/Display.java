import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.awt.*;

public class Display extends Application {
    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage primaryStage) throws Exception {
        int numRows = 3;
        int numCols = 4;

        GridPane gp = new GridPane();
        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numCols; col++) {
                int n = row * numCols + col;
                Label label = new Label(n + "");
                Circle circle = new Circle(20, Color.LIGHTCORAL);

                // this line doesn't like adding label to StackPane arg
                StackPane sp = new StackPane(circle);

                sp.setOnMouseClicked(event ->
                        System.out.println("clicked " + label.getText()));
                gp.add(sp, col, row);
            }
        }

        primaryStage.setScene(new Scene(gp));
        primaryStage.show();
    }
}
