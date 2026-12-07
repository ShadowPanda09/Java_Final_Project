import java.util.Arrays;

public class utilitesproperty extends property {
    private String type = "Utilities Property";
    private String name;
    private player owner;
    private int cost;
    private int curRent;
    private int[] posRent = new int[2];
    private static final int arraySize = 2;
    private boolean monopoly;
    private int mortgage;
    private int position;
    private boolean isMortgaged = false;

    public utilitesproperty(int position, int cost, int[] posRent, int curRent, int mortgage, String name){
        super(position, cost, posRent, curRent, mortgage, name);
    }

    /**
    * Description sets the possible rents of the property
    * method is used to set a new array of possible rents for the property array lenght has to be 2 for utilities properties
    * @param posRent the new int array of possible rents of the property
    */
    @Override
    public void setPosRent(int[] posRent) {
        this.posRent = Arrays.copyOf(posRent, arraySize);
    }

    //needs to be overridden because the curRent is calculated based on the dice roll and the number of utilities owned by the player
    /**
    * Description sets the current rent of the property
    * @param curRent the new int current rent of the property
    */
    @Override 
    public void setCurRent(int curRent) {
        this.curRent = curRent;
    }
    
}
