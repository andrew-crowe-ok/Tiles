import javafx.scene.paint.Color;

// Three categories of elements that can appear on a tile
// Ten elements per category
public class Tile {

    private final String[] FACES =
            {"(O_O)", "(X_X)", "(>_<)", "(T_T)", "(^_^)",
            "(*_*)","(?_?)","(=_=)","(Q.Q)","(+_+)"};

    private final Color[] COLORS =
            {Color.FUCHSIA, Color.SKYBLUE, Color.YELLOW, Color.LIME,
                Color.OLIVE,Color.SALMON, Color.RED, Color.ORANGE,
                Color.SLATEGRAY, Color.PINK};

    private final String[] NUMBERS =
            {"[̲̅$̲̅(̲̅ 1 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 5 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 10 ̲̅)̲̅$̲̅] ",
                "[̲̅$̲̅(̲̅ 20 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 50 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 100 ̲̅)̲̅$̲̅] ",
                "[̲̅$̲̅(̲̅ 250 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 500 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 750 ̲̅)̲̅$̲̅] ",
                "[̲̅$̲̅(̲̅ 1500 ̲̅)̲̅$̲̅] "};

    private String face = null;
    private Color color = null;
    private String number = null;

    /**
     *
     * @param i sets this tile's color to COLORS index i
     */
    public void setColor(int i) {
        this.color = COLORS[i];
    }

    /**
     *
     * @param i sets this tile's face to FACES index i
     */
    public void setFace(int i) {
        this.face = FACES[i];
    }

    /**
     *
     * @param i sets this tile's number to NUMBERS index i
     */
    public void setNumber(int i) {
        this.number = NUMBERS[i];
    }

    /**
     *
     * @return returns this tile's color
     */
    public Color getColor() {
        return color;
    }

    /**
     *
     * @return returns this tile's face
     */
    public String getFace() {
        return face;
    }

    /**
     *
     * @return returns this tile's number
     */
    public String getNumber() {
        return number;
    }
}