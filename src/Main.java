/*
Andrew Crowe
Main class, program entry point.
 */

public class Main{

    /**
     *
     * @param args
     */
    public static void main(String[] args) {

        Board testBoard = new Board();
        testBoard.generateGameBoard();
        testBoard.printBoard();
        System.out.print(testBoard.getBoard().length);
    }
}