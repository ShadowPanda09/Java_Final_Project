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
        this.position = position;
        this.cost = cost;
        this.posRent = posRent;
        this.curRent = curRent;
        this.mortgage = mortgage;
        this.name = name;
    }
    
}
