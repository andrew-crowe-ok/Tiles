// Three categories of elements that can appear on a tile
// Ten elements per category
public class Tile {
    private final String[] SHAPES =
            {"CIRCLE", "SQUARE", "TRIANGLE", "DIAMOND", "STAR",
                    "HEXAGON","OVAL","CROSS","LINE","ARROW"};
    private final String[] COLORS =
            {"RED", "BLUE", "YELLOW", "BLACK", "GREEN","PURPLE",
                    "WHITE","ORANGE","SILVER","PINK"};
    private final int[] NUMBERS = {0,1,2,3,4,5,6,7,8,9};

    private String shape = null;
    private String color = null;
    private int number = -1;

    public void setShape(int i) {
        this.shape = SHAPES[i];
    }

    public void setColor(int i) {
        this.color = COLORS[i];
    }

    public void setNumber(int i) {
        this.number = NUMBERS[i];
    }

    public String getColor() {
        return color;
    }

    public String getShape() {
        return shape;
    }

    public int getNumber() {
        return number;
    }
}