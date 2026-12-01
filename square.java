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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Defines what happens when a player lands on this square.
     * Subclasses should override this
     *
     * @param p the player who landed on the square
     */
    public void landOn(player p) {
        System.out.println(p.getName() + " landed on " + (name.isEmpty() ? "position " + position : name));
    }

    @Override
    public String toString() {
        return "Position " + position + ": " + (name.isEmpty() ? type : name + " (" + type + ")");
    }
}