/**
 * Andrew Crowe
 * 8/25/2025
 * Class contains arrays with all possible elements that
 * can be displayed on the board and stores the values
 * for those elements when the board is initially generated.
 * Afterward, Rectangles and Labels in the Display class
 * keep track of element matching and removal.
 * A 2D Tile array is generated in the Board class.
 */

package tiles;

import javafx.scene.paint.Color;


public class Tile {

    /**
     * Three categories of elements that can appear on a tile.
     * Ten elements per category. Corresponds to UNIQUE_ELEMENTS
     * constant in generateTileElements() in Board class.
     */

    private final Color[] COLORS =
            {Color.FUCHSIA, Color.SKYBLUE, Color.YELLOW, Color.LIME,
                    Color.OLIVE,Color.SALMON, Color.RED, Color.ORANGE,
                    Color.SLATEGRAY, Color.PINK};

    private final String[] FACES =
            {"(O_O)", "(X_X)", "(>_<)", "(T_T)", "(^_^)",
            "(*_*)","(?_?)","(=_=)","(Q.Q)","(+_+)"};

    private final String[] NUMBERS =
            {"[̲̅$̲̅(̲̅ 1 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 5 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 10 ̲̅)̲̅$̲̅] ",
                "[̲̅$̲̅(̲̅ 20 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 50 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 100 ̲̅)̲̅$̲̅] ",
                "[̲̅$̲̅(̲̅ 250 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 500 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 750 ̲̅)̲̅$̲̅] ",
                "[̲̅$̲̅(̲̅ 1500 ̲̅)̲̅$̲̅] "};

    private String face = null;
    private Color color = null;
    private String number = null;

    /**
     * @param i sets this tile's color to COLORS index i
     */
    public void setColor(int i) {
        this.color = COLORS[i];
    }

    /**
     * @param i sets this tile's face to FACES index i
     */
    public void setFace(int i) {
        this.face = FACES[i];
    }

    /**
     * @param i sets this tile's number to NUMBERS index i
     */
    public void setNumber(int i) {
        this.number = NUMBERS[i];
    }

    /**
     * @return returns this tile's color
     */
    public Color getColor() {
        return color;
    }

    /**
     * @return returns this tile's face
     */
    public String getFace() {
        return face;
    }

    /**
     * @return returns this tile's number
     */
    public String getNumber() {
        return number;
    }
}