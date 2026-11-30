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
}
