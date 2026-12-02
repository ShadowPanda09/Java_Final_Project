public class property extends square{
    private String type = "Property";
    private player owner;
    private int cost;
    private int curRent;
    private int[] posRent;
    private boolean monopoly;
    private int mortgage;
    private int position;
    private boolean isMortgaged = false;
    private String name;

    public property(int position, int cost, int[] posRent, int curRent, int mortgage, String name) {
        this.position = position;
        this.cost = cost;
        this.posRent = posRent;
        this.curRent = curRent;
        this.mortgage = mortgage;
        this.name = name;
    }

    public player getOwner() {
        return owner;
    }

    public void setOwner(player owner) {
        this.owner = owner;
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public int getCurRent() {
        return curRent;
    }

    public void setCurRent(int curRent) {
        this.curRent = curRent;
    }

    public int[] getPosRent() {
        return posRent;
    }

    public void setPosRent(int[] posRent) {
        this.posRent = posRent;
    }

    public boolean isMonopoly() {
        return monopoly;
    }

    public void setMonopoly(boolean monopoly) {
        this.monopoly = monopoly;
    }

    public int getMortgage() {
        return mortgage;
    }   

    public void setMortgage(int mortgage) {
        this.mortgage = mortgage;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public boolean isMortgaged() {
        return isMortgaged;
    }

    public void setMortgaged(boolean isMortgaged) {
        this.isMortgaged = isMortgaged;
    }
    

    public void tradeProperty(player owner){
        this.owner = owner;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    
}


/*
to-do:
getters and setters docs
buying
set owner
changing level
*/