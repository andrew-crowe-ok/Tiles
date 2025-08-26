import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import javax.swing.text.AttributeSet;
import javax.swing.text.Style;
import java.util.ArrayList;

public class Display extends Application {
    public static void main(String[] args) { launch(args); }

    @Override
    public void start (Stage primaryStage) throws Exception {
        int rows = 5;
        int cols = 4;

        GridPane gp = new GridPane();
        //GridPane.setConstraints(gp,3,4);
        gp.setPadding(new Insets(10,10,10,10));
        gp.setVgap(10);
        gp.setHgap(10);
        gp.setAlignment(Pos.CENTER);

        StackPane[][] stackPanes = new StackPane[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                Label number = new Label("NUMBER");
                number.setTextFill(Color.RED);
                Label shape = new Label("SHAPE");
                shape.setTextFill(Color.RED);
                Rectangle squareL =
                        new Rectangle(100,100,Color.BLUE);

                stackPanes[row][col] = new StackPane(squareL,number,shape);
                StackPane.setAlignment(number, Pos.BOTTOM_CENTER);
                StackPane.setAlignment(shape, Pos.TOP_CENTER);

                stackPanes[row][col].setOnMouseClicked(event ->
                        readTile(squareL,number,shape));

                gp.add(stackPanes[row][col], col, row);
            }
        }

        primaryStage.setScene(new Scene(gp));
        primaryStage.show();
    }

    ArrayList<Node> tileComparison = new ArrayList<>();

    public void readTile(Rectangle rectangle, Label number, Label shape) {
        if (rectangle.getFill() == Color.BLUE) {
            rectangle.setFill(Color.WHITE);
            System.out.print("\nTile was blue");

            rectangle.setStroke(Color.BLACK); // visual for selected tile
            tileComparison.add(rectangle);
            if (tileComparison.size() == 2) {
                // call method to compare tiles and execute game logic
            }
        } else {
            System.out.print("\nnow Tile is white");
        }
    }

    /*
    private void someMethod() {

        compare all elements in ArrayList.get(0) and ArrayList.get(1)

        if elements match
            remove elements
            update score
        else
            break combo

        remove stroke border from ArrayList(0)
        ArrayList.remove(0)

    }
     */
}
