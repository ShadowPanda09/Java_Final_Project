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

    public void purchaseProperty(property property){
        if (money > property.getCost()){
            money -= property.getCost();
            properties.add(property);
        }
    }

    public boolean isBankrupt(){

        if (this.money < 0){
            bankrupt = true;
        } 

        return bankrupt;
    }
}
