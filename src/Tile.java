public class Tile {
    private final String[] SHAPES =
            {"CIRCLE", "SQUARE", "TRIANGLE", "DIAMOND", "STAR"};
    private final String[] COLORS =
            {"RED", "BLUE", "YELLOW", "BLACK", "GREEN"};
    private final int[] NUMBERS = {1,2,3,4,5};

    private String shape = "";
    private String color = "";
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