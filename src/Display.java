import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Display extends Application {
    public static void main(String[] args) { launch(args); }

    /*
    @Override
    public void start(Stage primaryStage) throws Exception {
        int numRows = 4;
        int numCols = 5;

        GridPane gp = new GridPane();
        Rectangle square =
                new Rectangle(40,40,Color.BLUEVIOLET);
        Rectangle rectangle = new Rectangle(80,40,Color.RED);
        gp.add(square,0,0);
        gp.add(rectangle, 3,3);


        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numCols; col++) {
                int n = row * numCols + col;
                Label label = new Label(n + "");
                //Circle circle = new Circle(20, Color.LIGHTCORAL);
                Rectangle square =
                        new Rectangle(40,40,Color.BLUEVIOLET);
                //Line line = new Line(0,0,40,40);

                // this line doesn't like adding label to StackPane arg
                StackPane sp = new StackPane(square);
                //StackPane ln = new StackPane(line);

                sp.setOnMouseClicked(event ->
                        System.out.println("clicked " + label.getText()));
                gp.add(sp, col, row);
                //gp.add(ln, col, row);
            }
        }

        primaryStage.setScene(new Scene(gp));
        primaryStage.show();
    } */

    /*
    @Override
    public void start (Stage primaryStage) throws Exception {
        GridPane gp = new GridPane();
        gp.setAlignment(Pos.CENTER);

        gp.setPadding(new Insets(10,10,10,10));
        gp.setVgap(8);
        gp.setHgap(10);
        GridPane.setConstraints(gp,3,4);
        primaryStage.centerOnScreen();

        Rectangle squareL =
                new Rectangle(40,40,Color.GREEN);
        Circle circle =
                new Circle(20);
        Rectangle square2 =
                new Rectangle(40,40,Color.RED);
        Rectangle square3 =
                new Rectangle(40,40,Color.BLUE);
        Rectangle square4 =
                new Rectangle(40,40,Color.PURPLE);
        Rectangle square5 =
                new Rectangle(40,40,Color.BROWN);

        StackPane sp1 = new StackPane(squareL);
        StackPane cir1 = new StackPane(circle);
        StackPane sp2 = new StackPane(square2);
        StackPane sp3 = new StackPane(square3);
        StackPane sp4 = new StackPane(square4);
        StackPane sp5 = new StackPane(square5);

        gp.add(sp1,3,3);
        gp.add(cir1,3,0);
        gp.add(sp2,0,0);
        gp.add(sp3,3,4);
        gp.add(sp4,2,2);
        gp.add(sp5,2,3);

        primaryStage.setScene(new Scene(gp));
        primaryStage.show();
    } */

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

                int n = row * cols + col;

                Label number = new Label("NUMBER");
                Label shape = new Label("SHAPE");
                Rectangle squareL =
                        new Rectangle(100,100,Color.BLUE);
                /*
                Rectangle squareM =
                        new Rectangle(65,65,Color.RED);
                Circle circleS =
                        new Circle(15,Color.BLACK);
                 */
a
                stackPanes[row][col] = new StackPane(squareL,number,shape);
                StackPane.setAlignment(number, Pos.BOTTOM_CENTER);
                StackPane.setAlignment(shape, Pos.TOP_CENTER);



                stackPanes[row][col].setOnMouseClicked(event ->
                        System.out.println("clicked " + number.getText()));

                gp.add(stackPanes[row][col], col, row);
            }
        }

        primaryStage.setScene(new Scene(gp));
        primaryStage.show();
    }
}
