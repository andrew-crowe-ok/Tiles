/**
 * Andrew Crowe
 * 8/28/2025
 * Board class is responsible for generating random
 * tile elements and distributing them to Tile objects.
 * Call generateGameBoard() to use this class.
 */

package tiles;

import javafx.scene.paint.Color;
import java.util.Collections;
import java.util.ArrayList;

public class Board {
    private final int ROWS = 5;
    private final int COLS = 4;
    private final Tile[][] gameBoard = new Tile[ROWS][COLS];

    /**
     * Creates board layout and randomized matching elements.
     */
    public void generateGameBoard() {
        final int ELEMENT_CATEGORIES = 3;
        final int MAX_DUPLICATE_ELEMENTS = 4;
        int n = 0;

        // Populates 2D Tile array with instantiated Tiles
        for (int i = 0; i < ROWS; ++i) {
            for (int j = 0; j < COLS; ++j) {
                gameBoard[i][j] = new Tile();
            }
        }

        // Determines which tile elements will be present on board
        ArrayList<Integer> tileElements =
            generateTileElements((ROWS * COLS) / MAX_DUPLICATE_ELEMENTS);
        ArrayList<Integer> initialTileElements = new ArrayList<>(tileElements);

        // Duplicates initial set of tile elements to ensure an
        // even number of each element - required for a winnable game.
        while (n < (MAX_DUPLICATE_ELEMENTS - 1)) {
            tileElements.addAll(initialTileElements);
            ++n;
        }

        // Applies all elements to tile objects in gameBoard
        n = 0;
        while (n < ELEMENT_CATEGORIES) {
            applyTileElements(tileElements);
            ++n;
        }
    }

    /**
     * Generates an array of n unique elements,
     * selected randomly from arrays of elements
     * in Tile class.
     * @param n represents how many unique elements
     *          will appear in a game.
     * @return an integer array that consists of the
     * indices of arrays in the Tile class. Determines
     * which elements will be on the board.
     */
    private ArrayList<Integer> generateTileElements(int n) {
        final int UNIQUE_ELEMENTS = 10;
        ArrayList<Integer> randoms = new ArrayList<>();
        ArrayList<Integer> elements = new ArrayList<>();

        for (int i = 0; i < UNIQUE_ELEMENTS; ++i) {
            elements.add(i);
        }
        Collections.shuffle(elements);

        for (int i = 0; i < n; ++i) {
            randoms.add(elements.get(i));
        }
        return randoms;
    }

    /**
     * Distributes generated tile elements to Tiles.
     * @param tileElements integer array that corresponds
     *                     to the index of arrays (in the Tile class)
     *                     of pre-defined elements that can appear
     *                     on a tile.
     */
    private void applyTileElements(ArrayList<Integer> tileElements) {
        Collections.shuffle(tileElements);
        int n = 0;

        for (int i = 0; i < ROWS; ++i) {
            for (int j = 0; j < COLS; ++j) {
                if (gameBoard[i][j].getFace() == null) {
                    gameBoard[i][j].setFace(tileElements.get(n));
                } else if (gameBoard[i][j].getColor() == null) {
                    gameBoard[i][j].setColor(tileElements.get(n));
                } else if (gameBoard[i][j].getNumber() == null) {
                    gameBoard[i][j].setNumber(tileElements.get(n));
                }
                ++n;
            }
        }
    }

    /**
     * @return Board object, a 2D Tile array.
     */
    public Tile[][] getBoard(){
        return gameBoard;
    }

    /**
     * @return constant that represents # of rows on gameboard
     */
    public int getROWS() { return ROWS; }

    /**
     * @return constant that represents # of columns on gameboard
     */
    public int getCOLS() { return COLS; }

    /**
     * Displays text version of board layout and elements in terminal
     */
    public void printBoard() {
        System.out.print("\n");

        for (int i = 0; i < ROWS; ++i) {
            for (int j = 0; j < COLS; ++j) {
                String Face = gameBoard[i][j].getFace();
                Color color = gameBoard[i][j].getColor();
                String number = gameBoard[i][j].getNumber();

                System.out.print(Face);
                System.out.print(" ");
                System.out.print(color);
                System.out.print(" ");
                System.out.print(number);
                System.out.print("          ");
            }
            System.out.print("\n\n");
        }
    }
}