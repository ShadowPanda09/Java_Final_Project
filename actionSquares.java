/**
 * Represents a square on the board, Ex: Go, Chance, Tax, or Jail.
 */
public class actionSquares extends square {
    private String type = "actionSquares";
    private String actionType;
    private int amount;
    private int position;



    /**
     * Builds a new action square.
     *
     * @param position   the square's position on the board
     * @param actionType the type of action
     * @param amount     the dollar amount for the action
     */

    public actionSquares(int position, String actionType, int amount) {
        this.position = position;
        this.actionType = actionType;
        this.amount = amount;
    }


    /**
     * Gets the action type of this square.
     *
     * @return the action type
     */
    public String getActionType() {
        return actionType;
    }


    /**
     * Gets the dollar amount for the specific square.
     *
     * @return the amount
     */
    public int getAmount() {
        return amount;
    }


    /**
     * Gets the board position of this square.
     *
     * @return the position
     */
    public int getPosition() {
        return position;
    }
}
