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

    public player(String name){
        this.name = name;
    }

    public ArrayList<property> getProperties(){
        return properties;
    }

    public void setProperties(ArrayList<property> properties){
        this.properties = properties;
    }

    public int getMoney(){
        return money;
    }

    public void setMoney(int money){
        this.money = money;
    }

    public int getPosition(){
        return position;
    }

    public void setPosition(int position){
        this.position = position;
    }

    public int getJailTurns(){
        return jailTurns;
    }

    public void setJailTurns(int jailTurns){
        this.jailTurns = jailTurns;
    }

    public double getDoubles(){
        return doubles;
    }

    public void setDoubles(double doubles){
        this.doubles = doubles;
    }

    public boolean isBankrupt(){
        return bankrupt;
    }

    public void setBankrupt(boolean bankrupt){
        this.bankrupt = bankrupt;
    }

    public boolean isInJail(){
        return inJail;
    }

    public void setInJail(boolean inJail){
        this.inJail = inJail;
    }

    public boolean hasGetOutOfJailFree(){
        return getOutOfJailFree;
    }

    public void setGetOutOfJailFree(boolean getOutOfJailFree){
        this.getOutOfJailFree = getOutOfJailFree;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public boolean checkBankrupt(){

        if (this.money < 0){
            bankrupt = true;
        } 

        return bankrupt;
    }

    public int rollDie(){
        return (int)(Math.random() * 6 + 1);
    }
    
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

    public void tradeProp(player player, property property){
        property.tradeProperty(player);
        player.getProperties().add(property);
        properties.remove(property);
    }

    public void tradeMoney(player player, int num){
        if(this.money - num > 0){
            player.setMoney(player.getMoney() + num);
            this.money -= num;
        }
    }

    public void levelUpProperty(colorproperty property, int num){
        if(property.getHouseCost() < money){
            property.setLevel(property.getLevel() + num);
            money -= property.getHouseCost();
        }
    }

    public void mortgageProperty(property property){
        property.setMortgaged(true);
        money += property.getMortgage();
    }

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