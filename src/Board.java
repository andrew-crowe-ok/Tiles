import java.util.Collections;
import java.util.Objects;
import java.util.Random;
import java.util.ArrayList;

/**
 * 20 tile board
 */
public class Board {
    private final int ROWS = 4;
    private final int COLS = 5;
    private final int ELEMENT_CATEGORIES = 3;
    private final Tile[][] gameBoard = new Tile[ROWS][COLS];

    public void play()  {
        generateGameBoard();
        printBoard();
    }

    private void generateGameBoard() {
        ArrayList<Integer> tileElements = generateTileElements(ROWS*COLS);
        int n = 0;

        while (n < ELEMENT_CATEGORIES) {
            applyTileElements(tileElements);
            ++n;
        }
    }

    private ArrayList<Integer> generateTileElements(int n) {
        ArrayList<Integer> randoms = new ArrayList<>();

        for (int i = 0; i < n; ++i) {
            randoms.add(generateRandom());
        }
        return randoms;
    }
    private int generateRandom() {
        Random r = new Random();
        return r.nextInt(5);
    }
    private void applyTileElements(ArrayList<Integer> tileElements) {
        Collections.shuffle(tileElements);
        int n = 0;

        for (int i = 0; i < ROWS; ++i) {
            for (int j = 0; j < COLS; ++j) {
                System.out.print(" " + n);
                if (Objects.equals(gameBoard[i][j].getShape(), "")) {
                    gameBoard[i][j].setShape(tileElements.get(n));
                }
                else if (Objects.equals(gameBoard[i][j].getColor(), "")) {
                    gameBoard[i][j].setColor(tileElements.get(n));
                }
                else if (gameBoard[i][j].getNumber() == -1) {
                    gameBoard[i][j].setNumber(tileElements.get(n));
                }
                ++n;
            }
        }
    }

    private void printBoard () {
        for (int i = 0; i < ROWS; ++i) {
            for (int j = 0; j < COLS; ++j) {
                String shape = gameBoard[i][j].getShape();
                String color = gameBoard[i][j].getColor();
                int number = gameBoard[i][j].getNumber();

                System.out.print(shape);
                System.out.print(" ");
                System.out.print(color);
                System.out.print(" ");
                System.out.print(number);
                System.out.print("\n");
            }
        }
    }
}
