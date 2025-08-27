import javafx.scene.control.Label;
import javafx.scene.paint.Color;

// Three categories of elements that can appear on a tile
// Ten elements per category
public class Tile {
    private final String[] SHAPES =
            {"CIRCLE", "SQUARE", "TRIANGLE", "DIAMOND", "STAR",
            "HEXAGON","OVAL","CROSS","LINE","ARROW"};

    private final Color[] COLORS =
            {Color.CHOCOLATE, Color.BLUE, Color.YELLOW, Color.BLACK, Color.GREEN,
            Color.PURPLE, Color.MAROON, Color.ORANGE, Color.SILVER, Color.PINK};

    private final String[] NUMBERS =
            {"ZERO","ONE","TWO","THREE","FOUR","FIVE","SIX",
            "SEVEN","EIGHT","NINE"};

    private String shape = null;
    private Color color = null;
    private String number = null;

    public void setColor(int i) {
        this.color = COLORS[i];
    }

    public void setNumber(int i) {
        this.number = NUMBERS[i];
    }

    public void setShape(int i) {
        this.shape = SHAPES[i];
    }

    public Color getColor() {
        return color;
    }

    public String getNumber() {
        return number;
    }

    public String getShape() {
        return shape;
    }

    public void blankTile() { this.color = Color.WHITE; }

    public void removeNumber() { this.number = null; }

    public void removeShape() { this.shape = null; }
}