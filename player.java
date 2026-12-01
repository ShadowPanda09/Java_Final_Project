import java.util.ArrayList;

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

    public void purchaseProperty(property property){
        if (money > property.getCost()){
            money -= property.getCost();
            properties.add(property);
        }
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
    
    public void Move(){
        int die1 = this.rollDie();
        int die2 = this.rollDie();
        int move = die1 + die2;
        position = (position + move)%40;
        System.out.println("You rolled a " + move + "\nYour new position is " + position);
        if(die1 == die2){
            doubles++;
            System.out.println("WOW! You rolled doubles! This is your " + doubles + " time rolling doubles in a row");
            if(doubles == 3){
                doubles = 0;
                position = 10;
                inJail = true;
                System.out.println("Uh Oh. Three in a row means YOU'RE GOING TO JAIL!");
            } else{
                System.out.println("Roll again!");
                this.Move();
            }
        } else{
            doubles = 0;
        }
    }
}
