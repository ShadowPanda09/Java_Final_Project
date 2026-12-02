public class colorproperty extends property {
    private String type = "Color Property";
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

    public colorproperty(int position, int cost, String color, int[] posRent, int curRent, int mortgage, int houseCost){
        this.position = position;
        this.cost = cost;
        this.color = color;
        this.posRent = posRent;
        this.curRent = curRent;
        this.mortgage = mortgage;
        this.houseCost = houseCost;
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

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getHouseCost() {
        return houseCost;
    }

    public void setHouseCost(int houseCost) {
        this.houseCost = houseCost;
    }

}
