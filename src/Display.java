import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Display extends Application {

    public void start(Stage primaryStage) {
        // Group root = new Group();
        Button btn = new Button();
        btn.setText("Tile 1");
        btn.setOnAction(event ->
                System.out.print("Clicked Tile 1. "));

        Button btn2 = new Button();
        btn2.setText("Tile 2");
        btn2.setOnAction(event ->
                System.out.print("Clicked Tile 2. "));

        StackPane root = new StackPane();
        root.getChildren().add(btn);
        root.getChildren().add(btn2);

        Scene scene =
            new Scene(root, 500, 500);
        primaryStage.setTitle("Tiles");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
