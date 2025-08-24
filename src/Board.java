import java.util.Random;

public class Board {
    private Tile[][] gameBoard = new Tile[4][5];

    public void play()  {
        generateGameBoard();
    }

    private void generateGameBoard() {
        int n = 20;

        for (int i = 0; i < n; ++i) {
            System.out.print(generateRandom());
            System.out.print("\n");
        }
    }

    private int generateRandom() {
        Random r = new Random();
        return r.nextInt(5);
    }

}
