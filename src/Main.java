/*
Andrew Crowe
Main class, program entry point.
 */

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main {

    /**
     *
     * @param args
     */
    public static void main(String[] args) {
        Board testBoard = new Board();
        testBoard.generateGameBoard();
        testBoard.printBoard();
    }
}