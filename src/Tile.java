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
     * @param i COLORS index
     */
    public void setColor(int i) {
        this.color = COLORS[i];
    }

    /**
     *
     * @param i NUMBERS index
     */
    public void setNumber(int i) {
        this.number = NUMBERS[i];
    }

    /**
     *
     * @param i FACES index
     */
    public void setFace(int i) {
        this.face = FACES[i];
    }

    /**
     *
     * @return
     */
    public Color getColor() {
        return color;
    }

    /**
     *
     * @return
     */
    public String getNumber() {
        return number;
    }

    /**
     *
     * @return
     */
    public String getFace() {
        return face;
    }
}