import java.util.Arrays;

public class colorproperty extends property {
    private String type = "Color Property";
    private String name;
    private player owner;
    private int cost;
    private int curRent;
    private int[] posRent =  new int[7];
    private static final int arraySize = 7;
    private String color;
    private boolean monopoly;
    private int level;
    private int mortgage;
    private int position;
    private int houseCost;
    private boolean isMortgaged = false;

    public colorproperty(int position, int cost, String color, int[] posRent, int curRent, int mortgage, int houseCost, String name){
        super(position, cost, posRent, curRent, mortgage, name);
        this.color = color;
        this.houseCost = houseCost;
    }

    /**
    * Description returns the color of the property
    * @return the String color of the property
    */
    public String getColor() {
        return color;
    }

    /**
    * Description sets the color of the property
    * @param color the new String color of the property
    */
    public void setColor(String color) {
        this.color = color;
    }

    /**
    * Description returns the level of the property
    * Method is used to determine how many houses/hotels are on the property to determine rent
    * @return the int level of the property
    */
    public int getLevel() {
        return level;
    }

    /**
    * Description sets the level of the property 
    * Method is used to increment the number of houses/hotels on the property to change the rent
    * @param level the new int level of the property
    */
    public void setLevel(int level) {
        this.level = level;
    }

    /**
    * Description returns the house cost of the property
    * @return the int house cost of the property
    */
    public int getHouseCost() {
        return houseCost;
    }

    /**
    * Description sets the house cost of the property
    * @param houseCost the new int house cost of the property
    */
    public void setHouseCost(int houseCost) {
        this.houseCost = houseCost;
    }

    
    /**
    * Description sets the possible rents of the property
    * method is used to set a new array of possible rents for the property array lenght has to be 7 for color properties
    * @param posRent the new int array of possible rents of the property
    */
    @Override
    public void setPosRent(int[] posRent) {
        this.posRent = Arrays.copyOf(posRent, arraySize);
    }

}
