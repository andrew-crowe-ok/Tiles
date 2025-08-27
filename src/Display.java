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


import java.util.ArrayList;
import java.util.Collections;

public class Display extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    ArrayList<Node> tileArray = new ArrayList<>();

    @Override
    public void start (Stage primaryStage) throws Exception {
        int rows = 5;
        int cols = 4;

        // Links data from Board class to Display
        Board boardGetter = new Board();
        boardGetter.generateGameBoard();
        Tile[][] gameBoard = boardGetter.getBoard();

        GridPane gp = new GridPane();
        gp.setPadding(new Insets(10,10,10,10));
        gp.setVgap(10);
        gp.setHgap(10);
        gp.setAlignment(Pos.CENTER);

        StackPane[][] stackPanes = new StackPane[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Color color = gameBoard[row][col].getColor();

                Label number = new Label(gameBoard[row][col].getNumber());
                number.setTextFill(Color.RED);
                Label shape = new Label(gameBoard[row][col].getShape());
                shape.setTextFill(Color.RED);
                Rectangle squareL =
                        new Rectangle(100,100,color);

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



    public void readTile(Rectangle rectangle, Label number, Label shape) {
        if (rectangle.getFill() == Color.BLUE) {
            rectangle.setFill(Color.WHITE);
            System.out.print("\nTile was blue");

            rectangle.setStroke(Color.BLACK); // visual for selected tile
            tileArray.add(rectangle);
            if (tileArray.size() == 2) {
                // call method to compare tiles and execute game logic
            }
        } else {
            System.out.print("\nnow Tile is white");
        }
    }


    private void compareTiles(ArrayList<Node> tileArr) {
        boolean colorMatch;
        boolean numberMatch;
        boolean shapeMatch;
        Node node1 = tileArr.get(0);
        Node node2 = tileArr.get(1);

        //compare all elements in ArrayList.get(0) and ArrayList.get(1)

/*
        if elements match
            remove elements
            update score
        else
            break combo


        remove stroke border from ArrayList(0)
        ArrayList.remove(0)
*/
    }

}
