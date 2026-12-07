public class property extends square implements Comparable<property> {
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

    @Override
    public int compareTo(property other) {
        return Integer.compare(this.position, other.position);
    }

    /**
    * Description gets the owner of the property
    * @return the player owner of the property
    */
    public player getOwner() {
        return owner;
    }

    /**
    * Description sets the owner of the property
    * @param owner the new player owner of the property
    */
    public void setOwner(player owner) {
        this.owner = owner;
    }

    /**
    * Description gets the cost of the property
    * @return the int cost of the property
    */
    public int getCost() {
        return cost;
    }

    /**
    * Description sets the cost of the property
    * @param cost the new int cost of the property
    */
    public void setCost(int cost) {
        this.cost = cost;
    }

    /**
    * Description gets the current rent of the property
    * @return the int current rent of the property
    */
    public int getCurRent() {
        return curRent;
    }

    /**
    * Description sets the current rent of the property
    * @param curRent the new int current rent of the property
    */
    public void setCurRent(int curRent) {
        this.curRent = curRent;
    }

    /**
    * Description gets the possible rents of the property
    * @return the int array of possible rents of the property
    */
    public int[] getPosRent() {
        return posRent;
    }

    /**
    * Description sets the possible rents of the property
    * @param posRent the new int array of possible rents of the property
    */
    public void setPosRent(int[] posRent) {
        this.posRent = posRent;
    }

    /**
    * Description gets the monopoly status of the property
    * @return the boolean monopoly status of the property
    */
    public boolean isMonopoly() {
        return monopoly;
    }

    /**
    * Description sets the monopoly status of the property
    * @param monopoly the new boolean monopoly status of the property
    */
    public void setMonopoly(boolean monopoly) {
        this.monopoly = monopoly;
    }

    /**
    * Description gets the mortgage value of the property
    * @return the int mortgage value of the property
    */
    public int getMortgage() {
        return mortgage;
    }   

    /**
    * Description sets the mortgage value of the property
    * @param mortgage the new int mortgage value of the property
    */
    public void setMortgage(int mortgage) {
        this.mortgage = mortgage;
    }

    /**
    * Description gets the position of the property
    * @return int for the position of the property
    */
    public int getPosition() {
        return position;
    }

    /**
    * Description sets the position of the property
    * @param position the new int position of the property
    */
    public void setPosition(int position) {
        this.position = position;
    }

    /**
    * Description gets the mortgaged status of the property
    * @return the mortgaged status of the property boolean
    */
    public boolean isMortgaged() {
        return isMortgaged;
    }

    /**
    * Description sets the mortgaged status of the property
    * @param isMortgaged the mortgaged status of the property boolean
    */
    public void setMortgaged(boolean isMortgaged) {
        this.isMortgaged = isMortgaged;
    }
    
    /**
    * Description changes the owner of the property
    * @param owner the new player owner of the property
    */
    public void tradeProperty(player owner){
        this.owner = owner;
    }

    /**
    * Description gets the name of the property
    * @return the String name of the property
    */
    public String getName() {
        return name;
    }

    /**
    * Description sets the name of the property
    * @param name String for the property
    */
    public void setName(String name) {
        this.name = name;
    }
}