public class property extends square{
    private String type = "Property";
    private player owner;
    private int cost;
    private int curRent;
    private int[] posRent =  new int[7];
    private String color;
    private boolean monopoly;
    private int level;
    private int mortgage;
    private int position;
    private int houseCost;
    private boolean isMortgaged = false;

    public property(int position, int cost, String color, int[] posRent, int curRent, int mortgage, int houseCost){
        this.position = position;
        this.cost = cost;
        this.color = color;
        this.posRent = posRent;
        this.curRent = curRent;
        this.mortgage = mortgage;
        this.houseCost = houseCost;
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

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isMonopoly() {
        return monopoly;
    }

    public void setMonopoly(boolean monopoly) {
        this.monopoly = monopoly;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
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

    public int getHouseCost() {
        return houseCost;
    }

    public void setHouseCost(int houseCost) {
        this.houseCost = houseCost;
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

    public void tradeProperty(player newOwner){
        this.owner = newOwner;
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

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isMonopoly() {
        return monopoly;
    }

    public void setMonopoly(boolean monopoly) {
        this.monopoly = monopoly;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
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

    public int getHouseCost() {
        return houseCost;
    }

    public void setHouseCost(int houseCost) {
        this.houseCost = houseCost;
    }
    
}


/*
to-do:
getters and setters docs
buying
set owner
changing level
*/