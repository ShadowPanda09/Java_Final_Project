/**
 * Abstract base class representing a single space on the Monopoly board.
 */
public abstract class square {
    private String type;
    private int position;
    private String name;

/**
 * Default constructor so existing subclasses compile without changes.
 */
    public square() {
        this.type = "Square";
        this.position = 0;
        this.name = "";
    }

/**
     * Constructs a board square with a type, position, and name.
     *
     * @param type     the category of square Ex: Property, actionSquares
     * @param position the 0-39 index of the square on the board
     * @param name     the display name of each square
     */
    public square(String type, int position, String name) {
        this.type = type;
        this.position = position;
        this.name = name;
    }

/**
     * Overloaded constructor for squares without a name yet.
     *
     * @param type     the category of square
     * @param position the 0-39 index of the square on the board
     */
    public square(String type, int position) {
        this(type, position, "");
    }
}