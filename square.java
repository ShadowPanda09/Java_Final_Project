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
}