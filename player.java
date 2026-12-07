import java.util.ArrayList;
import java.util.Scanner;

public class player {

    private int money = 1500;
    private ArrayList<property> properties = new ArrayList<>();
    private boolean getOutOfJailFree = false;
    private int position = 0;
    private double doubles = 0;
    private String name;
    private boolean inJail = false;
    private int jailTurns = 0;
    private boolean bankrupt = false;

    /**
     * Constructor for player
     * @param name the name of the player
     */
    public player(String name){
        this.name = name;
    }

    /**
     * Getter for properties
     * @return the arraylist of properties
     */
    public ArrayList<property> getProperties(){
        return properties;
    }

    /**
     * Setter for properties
     * @param properties the new arraylist of properties the player has
     */
    public void setProperties(ArrayList<property> properties){
        this.properties = properties;
    }

    /**
     * Getter for money
     * @return the money the player has
     */
    public int getMoney(){
        return money;
    }

    /**
     * Setter for money
     * @param money the money the player has
     */
    public void setMoney(int money){
        this.money = money;
    }

    /**
     * Getter for position
     * @return the position of the player
     */
    public int getPosition(){
        return position;
    }

    /**
     * Setter for position
     * @param position the position the player is now at
     */
    public void setPosition(int position){
        this.position = position;
    }

    /**
     * Getter for number of turns in jail
     * @return the number of turns in jail
     */
    public int getJailTurns(){
        return jailTurns;
    }

    /**
     * Setter for jailturns
     * @param jailTurns the amount of turns the player has been in jail
     */
    public void setJailTurns(int jailTurns){
        this.jailTurns = jailTurns;
    }

    /**
     * Getter for doubles
     * @return the number of consecutive doubles rolled
     */
    public double getDoubles(){
        return doubles;
    }

    /**
     * Setter for doubles
     * @param doubles the number of consecutive doubles
     */
    public void setDoubles(double doubles){
        this.doubles = doubles;
    }

    /**
     * Getter for bankrupt
     * @return bankrupt true/false
     */
    public boolean isBankrupt(){
        return bankrupt;
    }

    /**
     * Setter for bankrupt
     * @param bankrupt are they bankrupt
     */
    public void setBankrupt(boolean bankrupt){
        this.bankrupt = bankrupt;
    }

    /**
     * Getter for jail
     * @return are they in jail
     */
    public boolean isInJail(){
        return inJail;
    }

    /**
     * Setter for jail
     * @param inJail are they in jail
     */
    public void setInJail(boolean inJail){
        this.inJail = inJail;
    }

    /**
     * Getter for get out of jail free
     * @return do they have a get out of jail free card
     */
    public boolean hasGetOutOfJailFree(){
        return getOutOfJailFree;
    }

    /**
     * Setter for get out of jail free
     * @param getOutOfJailFree do they have a get out of jail free card
     */
    public void setGetOutOfJailFree(boolean getOutOfJailFree){
        this.getOutOfJailFree = getOutOfJailFree;
    }

    /**
     * Getter for name
     * @return their name
     */
    public String getName(){
        return name;
    }

    /**
     * Setter for name
     * @param name their name
     */
    public void setName(String name){
        this.name = name;
    }

    /**
     * Check for bankruptcy
     * @return whether they are bankrupt
     */
    public boolean checkBankrupt(){

        if (this.money < 0){
            bankrupt = true;
        } 

        return bankrupt;
    }

    /**
     * Die roller
     * @return rolled number
     */
    public int rollDie(){
        return (int)(Math.random() * 6 + 1);
    }
    
    /**
     * Move logic - position updated and doubles handled
     * @return doubles true/false
     */
    public boolean Move(){
        int die1 = this.rollDie();
        int die2 = this.rollDie();
        int move = die1 + die2;
        position = (position + move)%40;
        System.out.println(this.name + " rolled a " + move + "\n" + this.name + "\'s new position is " + position);
        if(die1 == die2){
            doubles++;
            System.out.println("WOW! Doubles! This is the " + doubles + " time rolling doubles in a row");
            if(doubles == 3){
                doubles = 0;
                position = 10;
                inJail = true;
                System.out.println("Uh Oh. Three in a row means YOU'RE GOING TO JAIL!");
            } else{
                System.out.println("Roll again!");
                return true;
            }
        } else{
            doubles = 0;
        }
        return false;
    }

    /**
     * Property trader
     * @param player player to trade property to
     * @param property property to trade to said player
     */
    public void tradeProp(player player, property property){
        property.tradeProperty(player);
        player.getProperties().add(property);
        properties.remove(property);
    }

    /**
     * Money trader
     * @param player player to trade money with
     * @param num money to trade
     */
    public void tradeMoney(player player, int num){
        if(this.money - num > 0){
            player.setMoney(player.getMoney() + num);
            this.money -= num;
        }
    }

    /**
     * Level up property
     * @param property property to level up
     * @param num amount to level up by
     */
    public void levelUpProperty(colorproperty property, int num){
        if(property.getHouseCost() < money){
            property.setLevel(property.getLevel() + num);
            money -= property.getHouseCost();
        }
    }

    /**
     * Mortgage property
     * @param property property to mortgage
     */
    public void mortgageProperty(property property){
        property.setMortgaged(true);
        money += property.getMortgage();
    }

    /**
     * Purchase property
     * @param property property to purchase
     * @return whether we have enough money for that
     */
    public boolean purchaseProperty(property property){
        if (money > property.getCost()){
            money -= property.getCost();
            properties.add(property);
            property.setOwner(this);
            return true;
        } else{
            System.out.println("You don't have enough money for that. You have " + money + " dollars");
            return false;
        }
    }

    /**
     * Pay rent
     * @param rent amount to pay
     * @param owner who we pay it to
     */
    public void payRent(int rent, player owner){
        if(rent > money){
            //while money < rent, mortgage
            owner.setMoney(owner.getMoney() + money);
            money = 0;
            bankrupt = true;
        } else{
            money -= rent;
            owner.setMoney(owner.getMoney() + rent);
        }
    }

    /**
     * Take turn for user
     * @param board game board to move on
     * @param gui gui of the game
     * @return doubles true/false
     */
    public boolean takeTurn(ArrayList<square> board, monopolyGUI gui){
        boolean again = this.Move();
        Scanner input = new Scanner(System.in);
                for(int i = 0; i < board.size(); i++){
                    if(board.get(i).getPosition() == this.getPosition()){
                        gui.refresh();
                        if (board.get(i) instanceof property){
                            property currentProperty = (property)(board.get(i));
                            if(currentProperty.getOwner() == null){
                                System.out.print("Would you like to purchase " + currentProperty.getName() + " for " + currentProperty.getCost() + " dollars?");
                                if(input.next().equalsIgnoreCase("Y")){
                                    if(this.purchaseProperty(currentProperty))
                                        System.out.println("You bought " + currentProperty.getName() + ". You now have " + this.getMoney() + " dollars left.");
                                }
                            } else{
                                this.payRent(currentProperty.getCurRent(), currentProperty.getOwner());
                            }
                        }
                        else{
                            actionSquares currentSquare = (actionSquares)board.get(i);
                            if(currentSquare.getActionType() == "Tax"){
                                this.setMoney(this.getMoney() - currentSquare.getAmount());
                            }
                        }
                    }
                }
            return again;
    }

    /**
     * Take turn for AI (similar to user)
     * @param board board of monopoly
     * @return doubles true/false
     */
    public boolean aiTakeTurn(ArrayList<square> board){
        boolean again = this.Move();
                for(int i = 0; i < board.size(); i++){
                    if(board.get(i).getPosition() == this.getPosition()){
                        if (board.get(i) instanceof property){
                            property currentProperty = (property)(board.get(i));
                            if(currentProperty.getOwner() == null){
                                    this.purchaseProperty(currentProperty);
                                    System.out.println(this.name + " bought " + currentProperty.getName() + ". " + this.name + " now has " + this.getMoney() + " dollars left.");
                            } else{
                                this.payRent(currentProperty.getCurRent(), currentProperty.getOwner());
                            }
                        }
                        else{
                            actionSquares currentSquare = (actionSquares)board.get(i);
                            if(currentSquare.getActionType() == "Tax"){
                                this.setMoney(this.getMoney() - currentSquare.getAmount());
                            }
                        }
                    }
                }
            return again;
    }

    
}