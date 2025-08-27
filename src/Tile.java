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

    public void setShape(int i) {
        this.shape = SHAPES[i];
    }

    public void setColor(int i) {
        this.color = COLORS[i];
    }

    public void setNumber(int i) {
        this.number = NUMBERS[i];
    }

    public Color getColor() {
        return color;
    }

    public String getShape() {
        return shape;
    }

    public String getNumber() {
        return number;
    }
}