import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import java.util.ArrayList;

public class Display extends Application {

    public static void main(String[] args) {launch(args);}

    Board boardGetter = new Board();
    Tile[][] gameBoard = boardGetter.getBoard();

    StackPane[][] stackPanes = new StackPane[5][4];

    ArrayList<Rectangle> rectangleArray = new ArrayList<>();
    ArrayList<Label> numberArray = new ArrayList<>();
    ArrayList<Label> shapeArray = new ArrayList<>();

    private int rowIndex;
    private int colIndex;
    // Global variables because setOnMouseClicked
    // will not pass variables that are not final

    @Override
    public void start (Stage primaryStage) throws Exception {
        int rows = 5;
        int cols = 4;

        GridPane gp = new GridPane();
        gp.setPadding(new Insets(10,10,10,10));
        gp.setVgap(10);
        gp.setHgap(10);
        gp.setAlignment(Pos.CENTER);


        boardGetter.generateGameBoard();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                rowIndex = row;
                colIndex = col;
                final String n = row + ", " + col + "\n";

                Color color = gameBoard[row][col].getColor();

                Label number = new Label(gameBoard[row][col].getNumber());
                number.setTextFill(Color.RED);
                Label shape = new Label(gameBoard[row][col].getShape());
                shape.setTextFill(Color.RED);
                Rectangle rectangle =
                        new Rectangle(100,100,color);

                stackPanes[row][col] = new StackPane(rectangle,number,shape);
                StackPane.setAlignment(number, Pos.BOTTOM_CENTER);
                StackPane.setAlignment(shape, Pos.TOP_CENTER);

                if (rectangle.getFill() != Color.WHITE) {
                    stackPanes[row][col].setOnMouseClicked(
                event -> readTile(rectangle, number, shape));
                }
                gp.add(stackPanes[row][col], col, row);
            }
        }

        primaryStage.setScene(new Scene(gp));
        primaryStage.show();
    }

    private void readTile(Rectangle rectangle, Label number, Label shape) {

        rectangle.setStroke(Color.BLACK);
        System.out.print("readTile\n");

        rectangleArray.add(rectangle);
        numberArray.add(number);
        shapeArray.add(shape);

        if (rectangleArray.size() == 2) {
            compareTiles(rectangleArray,numberArray,shapeArray);
        }
    }


    private void compareTiles(ArrayList<Rectangle> rectArr,
                ArrayList<Label> numArr, ArrayList<Label> shapeArr) {

        System.out.print("compareTiles\n");

        boolean colorMatch;
        boolean numberMatch;
        boolean shapeMatch;
        int matches = 0;

        Rectangle rec1 = rectArr.get(0);
        System.out.print(rec1.toString() + "\n");

        if (rectArr.get(0) == rectArr.get(1)) {
            colorMatch = true;
            rectArr.get(0).setFill(Color.WHITE);
            rectArr.get(1).setFill(Color.WHITE);
            stackPanes[rowIndex][colIndex].getChildren().removeAll();
            gameBoard[rowIndex][colIndex].blankTile();
            matches++;
            System.out.print("Colors match\n");
        }
        if (numArr.get(0) == numArr.get(1)) {
            numberMatch = true;
            numArr.get(0).setText(null);
            numArr.get(1).setText(null);
            gameBoard[rowIndex][colIndex].removeNumber();
            matches++;
            System.out.print("Numbers match\n");
        }
        if (shapeArr.get(0) == shapeArr.get(1)) {
            shapeMatch = true;
            shapeArr.get(0).setText(null);
            shapeArr.get(1).setText(null);
            gameBoard[rowIndex][colIndex].removeShape();
            matches++;
            System.out.print("Shapes match\n");
        }

        rectArr.get(0).setStroke(null);
        rectArr.get(1).setStroke(Color.BLACK);
        
        rectArr.removeFirst();
        numArr.removeFirst();
        shapeArr.removeFirst();
    }

}
