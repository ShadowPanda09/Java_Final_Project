public class utilitesproperty extends property {
    private String type = "Utilities Property";
    private String name;
    private player owner;
    private int cost;
    private int curRent;
    private int[] posRent = new int[2];
    private boolean monopoly;
    private int mortgage;
    private int position;
    private boolean isMortgaged = false;

    public utilitesproperty(int position, int cost, int[] posRent, int curRent, int mortgage, String name){
        super(position, cost, posRent, curRent, mortgage, name);
    }
    
}
