import javafx.scene.paint.Color;

// Three categories of elements that can appear on a tile
// Ten elements per category
public class Tile {
    private final String[] FACES =
            {"(O_O)", "(X_X)", "(>_<)", "(T_T)", "(^_^)",
            "(*_*)","(?_?)","(=_=)","(Q.Q)","(+_+)"};

    private final Color[] COLORS =
            {Color.FUCHSIA, Color.SKYBLUE, Color.YELLOW, Color.LIME,
                Color.OLIVE,Color.LIGHTSALMON, Color.RED, Color.ORANGE,
                Color.SLATEGRAY, Color.PINK};

    private final String[] NUMBERS =
            {"[̲̅$̲̅(̲̅ 1 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 5 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 10 ̲̅)̲̅$̲̅] ",
                "[̲̅$̲̅(̲̅ 20 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 50 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 100 ̲̅)̲̅$̲̅] ",
                "[̲̅$̲̅(̲̅ 250 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 500 ̲̅)̲̅$̲̅] ","[̲̅$̲̅(̲̅ 750 ̲̅)̲̅$̲̅] ",
                "[̲̅$̲̅(̲̅ 1500 ̲̅)̲̅$̲̅] "};

    private String face = null;
    private Color color = null;
    private String number = null;
    public boolean removed = false;

    public void setColor(int i) {
        this.color = COLORS[i];
    }

    public void setNumber(int i) {
        this.number = NUMBERS[i];
    }

    public void setFace(int i) {
        this.face = FACES[i];
    }

    public Color getColor() {
        return color;
    }

    public String getNumber() {
        return number;
    }

    public String getFace() {
        return face;
    }

    public void blankTile() {
        this.color = Color.WHITE;
        if (this.number == null && this.face == null) {
            removed = true;
        }
    }

    public void removeNumber() {
        this.number = null;
        if (this.color == null && this.face == null) {
            removed = true;
        }
    }

    public void removeFace() {
        this.face = null;
        if (this.number == null && this.color == null) {
            removed = true;
        }
    }
}