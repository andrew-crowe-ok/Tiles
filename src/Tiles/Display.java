/**
 * Andrew Crowe
 * 8/28/2025
 * Creates and maintains GUI.
 * Program entry point.
 */

package tiles;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Objects;

public class Display extends Application {

    Board boardGetter = new Board();
    Tile[][] gameBoard = boardGetter.getBoard();
    final int ROWS = boardGetter.getROWS();
    final int COLS = boardGetter.getCOLS();
    final int boardSize = ROWS * COLS;

    StackPane[][] stackPanes = new StackPane[ROWS][COLS];
    Rectangle[][] rectangles = new Rectangle[ROWS][COLS];
    Label[][] faces = new Label[ROWS][COLS];
    Label[][] numbers = new Label[ROWS][COLS];

    ArrayList<Rectangle> rectangleArray = new ArrayList<>();
    ArrayList<Label> numberArray = new ArrayList<>();
    ArrayList<Label> faceArray = new ArrayList<>();
    Rectangle selection = null;

    private int clickCount = 0;
    private int streak = 0;
    private int longestStreak = 0;
    private boolean gameOver = false;
    Label infoLabel = new Label();
    String s = "Longest streak: " + longestStreak +
                "\nCurrent streak: " + streak;

    /**
     * Starts program
     * @param args args
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Creates GUI
     * @param primaryStage the primary stage for this application, onto which
     * the application scene can be set.
     * Applications may create other stages, if needed, but they will not be
     * primary stages.
     */
    @Override
    public void start(Stage primaryStage) {
        int rows = 5;
        int cols = 4;

        GridPane gp = new GridPane();
        gp.setPadding(new Insets(5, 5, 5, 5));
        gp.setVgap(10);
        gp.setHgap(10);
        gp.setAlignment(Pos.CENTER);

        BorderStrokeStyle bSS = BorderStrokeStyle.SOLID;
        BorderWidths bW = BorderWidths.DEFAULT;
        BorderStroke bS = new BorderStroke(null, bSS, null, bW);
        Border border = new Border(bS);
        final double NUMBER_FONT = 15;
        final double SHAPE_FONT = 18;

        boardGetter.generateGameBoard();

        // For loops construct the grid for Tile placement
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                String n = (row + 1) + "," + (col + 1);

                Color color = gameBoard[row][col].getColor();

                Label number = new Label(gameBoard[row][col].getNumber());
                number.setTextFill(Color.BLACK);
                number.setFont(new Font(NUMBER_FONT));
                number.autosize();
                number.setPadding(new Insets(10));

                Label face = new Label(gameBoard[row][col].getFace());
                face.setTextFill(Color.BLACK);
                face.setFont(new Font(SHAPE_FONT));
                face.autosize();
                face.setPadding(new Insets(10));

                Rectangle rectangle =
                        new Rectangle(100, 100, color);
                rectangle.setId(n);

                rectangles[row][col] = rectangle;
                faces[row][col] = face;
                numbers[row][col] = number;

                stackPanes[row][col] = new StackPane(rectangle, face, number);
                StackPane.setAlignment(face, Pos.TOP_CENTER);
                StackPane.setAlignment(number, Pos.BOTTOM_CENTER);
                stackPanes[row][col].setBorder(border);

                stackPanes[row][col].setOnMouseClicked(
                event -> readTile(rectangle, face, number));

                gp.add(stackPanes[row][col], col, row);
            }
        }

        infoLabel.setAlignment(Pos.TOP_LEFT);
        infoLabel.prefWidth(100);
        infoLabel.setWrapText(true);
        infoLabel.setTextFill(Color.WHITE);
        Rectangle infoRectangle =
                new Rectangle(100, 100, Color.BLACK);
        StackPane infoTile = new StackPane(infoRectangle, infoLabel);
        infoTile.setMaxWidth(100);
        gp.add(infoTile, 4, 2);

        primaryStage.setTitle("Tiles by Andrew Crowe");
        primaryStage.setScene(new Scene(gp));
        primaryStage.show();
    }

    /**
     * Called by getOnMouseClick event that is
     * in the nested for loop in start method.
     * Reads the selected tile and determines if
     * it is a valid selection that should be compared
     * to the previous selection.
     * @param rectangle contains fill color of clicked tile
     * @param face contains text emoticon of clicked tile
     * @param number contains text number of clicked tile
     */
    private void readTile(Rectangle rectangle, Label face, Label number) {
        clickCount++;
        if (gameOver) { return; }

        boolean allNull = nullCheck(rectangle, number, face);

        if (allNull || rectangle == selection) { return; }

        selection = rectangle;

        rectangle.setStroke(Color.BLACK);
        rectangle.setStrokeWidth(4);

        rectangleArray.add(rectangle);
        numberArray.add(number);
        faceArray.add(face);

        if (rectangleArray.size() == 2
            && !nullCheck(rectangleArray.getFirst().getId(),faceArray
                .getFirst().getText(),numberArray.getFirst().getText())) {
            compareTiles(rectangleArray, numberArray, faceArray);
        }
    }

    /**
     * Checks tiles for matches.
     * @param rectArr contains array of 0-2 Rectangles
     * @param faceArr contains array of 0-2 text emoticon Labels
     * @param numArr contains array of 0-2 text number Labels
     */
    private void compareTiles(ArrayList<Rectangle> rectArr,
                  ArrayList<Label> numArr, ArrayList<Label> faceArr) {

        boolean matches = false;

        Paint color1 = rectArr.get(0).getFill();
        Paint color2 = rectArr.get(1).getFill();
        String id1 = rectArr.get(0).getId();
        String id2 = rectArr.get(1).getId();
        String face1 = faceArr.get(0).getText();
        String face2 = faceArr.get(1).getText();
        String num1 = numArr.get(0).getText();
        String num2 = numArr.get(1).getText();

        if (color1 == color2 && color1 != Color.TRANSPARENT) {
            rectArr.get(0).setFill(Color.TRANSPARENT);
            rectArr.get(0).setId(null);
            rectArr.get(1).setFill(Color.TRANSPARENT);
            rectArr.get(1).setId(null);
            matches = true;
        }
        if (Objects.equals(face1, face2) && face1 != null) {
            faceArr.get(0).setText(null);
            faceArr.get(1).setText(null);
            matches = true;
        }
        if (Objects.equals(num1, num2) && num1 != null) {
            numArr.get(0).setText(null);
            numArr.get(1).setText(null);
            matches = true;
        }

        if (!matches && !nullCheck(id1, face1, face2)
                && !nullCheck(id2, face2, num2)) {
            updateStreak(0);

            rectArr.get(0).setStroke(null);
            rectArr.get(1).setStroke(Color.BLACK);

            rectArr.removeFirst();
            numArr.removeFirst();
            faceArr.removeFirst();

        } else if (!matches){
            updateStreak(0);

            rectArr.get(0).setStroke(null);
            rectArr.get(1).setStroke(Color.BLACK);

            rectArr.removeFirst();
            numArr.removeFirst();
            faceArr.removeFirst();

        } else {
            updateStreak(1);

            rectArr.get(0).setStroke(null);
            rectArr.get(1).setStroke(Color.BLACK);

            rectArr.removeFirst();
            numArr.removeFirst();
            faceArr.removeFirst();
        }

        if (rectArr.size() == 1
            && nullCheck(rectArr.getFirst().getId(),
                faceArr.getFirst().getText(),
                numArr.getFirst().getText())) {
            rectArr.getFirst().setStroke(null);
            rectArr.removeFirst();
            faceArr.removeFirst();
            numArr.removeFirst();
        }

        gameStatus();
    }

    /**
     * Checks parameters for null values
     * @param rectangle contains Rectangle with fill color of clicked tile
     * @param face contains Label text emoticon of clicked tile
     * @param number contains Label text number of clicked tile
     * @return true only if all parameters are null
     */
    private boolean nullCheck(Rectangle rectangle, Label face, Label number) {
        return rectangle.getId() == null &&
                face.getText() == null && number.getText() == null;
    }

    /**
     * Checks parameters for null values
     * @param rectangle contains String fill color of clicked tile
     * @param face contains String text emoticon of clicked tile
     * @param number contains String text number of clicked tile
     * @return true only if all tile elements are null
     */
    private boolean nullCheck(String rectangle, String face, String number) {
        return rectangle == null && face == null && number == null;
    }

    /**
     * Updates/breaks streaks.
     * @param val 0 or 1
     */
    private void updateStreak(int val) {

        if (val == 0 &&
                !nullCheck(selection,faceArray.get(1),numberArray.get(1))) {
            streak = 0;
        } else {
            streak++;
        }

        if (streak > longestStreak) {
            longestStreak = streak;
        }

        s = "Longest streak: " + longestStreak +
                "\nCurrent streak: " + streak;
        infoLabel.setText(s);
    }

    /**
     * After clickCount reaches # of tiles on board,
     * this method is called after every click to iterate
     * through all tile elements. Once all elements are
     * null, the game is over.
     */
    private void gameStatus() {
        int emptyTiles = 0;

        if (clickCount > boardSize) {
            for (int i = 0; i < ROWS; i++) {
                for (int j = 0; j < COLS; j++) {
                    if (nullCheck(rectangles[i][j],faces[i][j],numbers[i][j])) {
                        emptyTiles++;
                    }
                }
            }
        }
        if (emptyTiles == boardSize) {
            s = "GAME OVER\n" + "Longest streak: " + longestStreak;
            infoLabel.setText(s);
            gameOver = true;
        }
    }

    /**
     * Prints contents of Rectangle arrays for debug.
     * @param arrayList contains Rectangles.
     */
    private void recArrToString(ArrayList<Rectangle> arrayList) {
        for (Rectangle rectangle : arrayList) {
            System.out.print(rectangle.getId() + " ");
        }
    }

    /**
     * Prints contents of Label arrays for debug.
     * @param arrayList contains Labels
     */
    private void labelArrToString(ArrayList<Label> arrayList) {
        for (Label label : arrayList) {
            System.out.print(label.getText() + " ");
        }
    }
}
