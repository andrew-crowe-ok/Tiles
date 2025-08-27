import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Objects;

public class Display extends Application {

    public static void main(String[] args) {launch(args);}

    Board boardGetter = new Board();
    Tile[][] gameBoard = boardGetter.getBoard();

    StackPane[][] stackPanes = new StackPane[5][4];

    ArrayList<Rectangle> rectangleArray = new ArrayList<>();
    ArrayList<Label> numberArray = new ArrayList<>();
    ArrayList<Label> shapeArray = new ArrayList<>();
    Rectangle selection = null;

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
                String n = (row+1) + "," + (col+1);

                Color color = gameBoard[row][col].getColor();

                Label number = new Label(gameBoard[row][col].getNumber());
                number.setTextFill(Color.BLACK);
                //number.set
                Label shape = new Label(gameBoard[row][col].getShape());
                shape.setTextFill(Color.BLACK);
                Rectangle rectangle =
                        new Rectangle(100,100,color);
                rectangle.setId(n);

                stackPanes[row][col] = new StackPane(rectangle,number,shape);
                StackPane.setAlignment(number, Pos.BOTTOM_CENTER);
                StackPane.setAlignment(shape, Pos.TOP_CENTER);

                stackPanes[row][col].setOnMouseClicked(
                event -> readTile(rectangle, number, shape));

                gp.add(stackPanes[row][col], col, row);
            }
        }

        primaryStage.setScene(new Scene(gp));
        primaryStage.show();
    }

    private void readTile(Rectangle rectangle, Label number, Label shape) {

        System.out.print("\n\nREADING TILE\n");
        boolean allNull = nullCheck(rectangle,number,shape);

        if (allNull || rectangle == selection) {
            System.out.print("INVALID SELECTION\n");
            System.out.print("RECTANGLE ARRAY CONTENTS: ");
            recArrToString(rectangleArray);
            System.out.print("\nSHAPE ARRAY CONTENTS: ");
            labelArrToString(shapeArray);
            System.out.print("\nNUMBER ARRAY CONTENTS: ");
            labelArrToString(numberArray);
            System.out.print("\n");
            return;
        }

        selection = rectangle;
        String r = selection.getId();
        String s = shape.getText();
        String num = number.getText();
        System.out.print("Selection: " + r + " " + s + " " + num + "\n");

        rectangle.setStroke(Color.BLACK);
        rectangle.setStrokeWidth(4);

        rectangleArray.add(rectangle);
        numberArray.add(number);
        shapeArray.add(shape);

        System.out.print("RECTANGLE ARRAY CONTENTS: ");
        recArrToString(rectangleArray);
        System.out.print("\nSHAPE ARRAY CONTENTS: ");
        labelArrToString(shapeArray);
        System.out.print("\nNUMBER ARRAY CONTENTS: ");
        labelArrToString(numberArray);
        System.out.print("\n");

        if (rectangleArray.size() == 2) {
            compareTiles(rectangleArray,numberArray,shapeArray);
        } /* else {
            System.out.print("allNull failed\n");
        } */
    }


    private void compareTiles(ArrayList<Rectangle> rectArr,
                ArrayList<Label> numArr, ArrayList<Label> shapeArr) {

        System.out.print("COMPARING TILES\n");

        boolean colorMatch = false;
        boolean numberMatch = false;
        boolean shapeMatch = false;
        int matches = 0;

        Paint color1 = rectArr.get(0).getFill();
        Paint color2 = rectArr.get(1).getFill();
        String shape1 = shapeArr.get(0).getText();
        String shape2 = shapeArr.get(1).getText();
        String num1 = numArr.get(0).getText();
        String num2 = numArr.get(1).getText();

        if (color1 == color2 && color1 != Color.WHITE) {
            colorMatch = true;
            System.out.print("Removed " + rectArr.get(0).getId() + " and " + rectArr.get(1).getId() + "\n");
            rectArr.get(0).setFill(null);
            rectArr.get(1).setFill(null);
            //gameBoard[rowIndex][colIndex].blankTile();
            matches++;
        }
        if (Objects.equals(shape1, shape2) && shape1 != null) {
            shapeMatch = true;
            System.out.print("Removed " + shapeArr.get(0).getText() + "\n");
            shapeArr.get(0).setText(null);
            shapeArr.get(1).setText(null);
            //gameBoard[rowIndex][colIndex].removeShape();
            matches++;
        }
        if (Objects.equals(num1, num2) && num1 != null) {
            numberMatch = true;
            System.out.print("Removed " + numArr.get(0).getText() + "\n");
            numArr.get(0).setText(null);
            numArr.get(1).setText(null);
            //gameBoard[rowIndex][colIndex].removeNumber();
            matches++;
        }

        if (matches == 3) {
            stackPanes[rowIndex][colIndex].getChildren().removeAll();
        }
        if (matches == 0) {
            System.out.print("\nNO MATCH - TRY AGAIN\n");
            System.out.print("RECTANGLE ARRAY CONTENTS: ");
            recArrToString(rectangleArray);
            System.out.print("\nSHAPE ARRAY CONTENTS: ");
            labelArrToString(shapeArray);
            System.out.print("\nNUMBER ARRAY CONTENTS: ");
            labelArrToString(numberArray);
            System.out.print("\n");
        }

        rectArr.get(0).setStroke(null);
        rectArr.get(1).setStroke(Color.BLACK);
        
        rectArr.removeFirst();
        numArr.removeFirst();
        shapeArr.removeFirst();
    }

    private boolean nullCheck(Rectangle rectangle, Label number, Label shape) {
        return rectangle.getFill() == null && number.getText() == null
                && shape.getText() == null;
    }

    private void recArrToString(ArrayList<Rectangle> arrayList) {
        for (Rectangle rectangle : arrayList) {
            System.out.print(rectangle.getId() + " ");
        }
    }
    private void labelArrToString(ArrayList<Label> arrayList) {
        for (Label label : arrayList) {
            System.out.print(label.getText() + " ");
        }
    }

}
