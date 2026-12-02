import java.util.Scanner;
import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        player User = null;
        player p2 = null;
        player p3 = null;
        player p4 = null;
        Scanner input = new Scanner(System.in);
        System.out.println("*-----------------------------*");
        System.out.println("--------M O N O P O L Y--------");
        System.out.println("*-----------------------------*");
        System.out.print("Enter number of players (up to 4): ");
        int playerCount = input.nextInt();
        System.out.println("*-----------------------------*");
        System.out.println(" ");
        System.out.println(" ");


        // Error handling
        if (playerCount > 4 || playerCount < 2) {
            System.out.println("*-----------------------------*");
            System.out.println("-------------ERROR------------");
            System.out.println("*-----------------------------*");
            System.out.print("Number of Players must be between 2-4");
            return;
        }

        // Entering Player Names //
        System.out.println("*-----------------------------*");
        System.out.println("*-----------------------------*");
        System.out.println("---------PLAYER NAMES---------");
        System.out.println("*-----------------------------*");
        System.out.println("*-----------------------------*");
        System.out.println(" ");

        System.out.print("Enter Player 1's Name: ");
        String name1 = input.next();
        User = new player(name1);
        System.out.println("*-----------------------------*");
        System.out.println(" ");
        System.out.println(" ");
            
        System.out.print("Enter Player 2's Name: ");
        String name2 = input.next();
        p2 = new player(name2);
        System.out.println("*-----------------------------*");
        System.out.println(" ");
        System.out.println(" ");

        if (playerCount == 3) {
            
            System.out.print("Enter Player 3's Name: ");
            String name3 = input.next();
            p3 = new player(name3);
            System.out.println("*-----------------------------*");
            System.out.println(" ");
            System.out.println(" ");
        }
      
          if (playerCount == 4) {
            
            System.out.print("Enter Player 4's Name: ");
            String name4 = input.next();
            p4 = new player(name4);
            System.out.println("*-----------------------------*");
            System.out.println(" ");
            System.out.println(" ");
        }

        

      

      // Rolling the Dice //
        System.out.println("*-----------------------------*");
        System.out.println("*-----------------------------*");
        System.out.println("-----------DICE ROLL----------");
        System.out.println("*-----------------------------*");
        System.out.println("*-----------------------------*");
        System.out.println(" ");

        int roll1 = User.rollDie() + User.rollDie();
        System.out.println(User.getName() + " rolled a: " + roll1);

        int roll2 = p2.rollDie() + p2.rollDie();
        System.out.println(p2.getName() + " rolled a: " + roll2);

        int highestRoll = roll1;
        player firstPlayer = User;

        if (roll2 > highestRoll) {
            highestRoll = roll2;
            firstPlayer = p2;
        }

        if (playerCount == 3) {
            int roll3 = p3.rollDie() + p3.rollDie();
            System.out.println(p3.getName() + " rolled a: " + roll3);

            if (roll3 > highestRoll) {
                highestRoll = roll3;
                firstPlayer = p3;
            }
        }

        if (playerCount == 4) {
            int roll4 = p4.rollDie() + p4.rollDie();
            System.out.println(p4.getName() + " rolled a: " + roll4);

            if (roll4 > highestRoll) {
                highestRoll = roll4;
                firstPlayer = p4;
            }
        }

        System.out.println("*-----------------------------*");
        System.out.println(firstPlayer.getName() + " rolled the highest with a number of " + highestRoll + "! \n They will start first.");
        System.out.println("*-----------------------------*");
        System.out.println(" ");
        System.out.println(" ");

        actionSquares goSquare = new actionSquares(0, "Go", 200);
        property mediterraneanAvenue = new property(1, 60, "Brown", new int[] {2, 4, 10, 30, 90, 160, 250}, 2, 30, 50);
        actionSquares communityChestOne= new actionSquares(2, "Community Chest", 0);
        property balticAvenue = new property(3, 60, "Brown", new int[] {4, 8, 20, 60, 180, 320, 450}, 4, 30, 50);
        actionSquares incomeTax = new actionSquares(4, "Tax", 200);
        //reading rail road
        property orientalAvenue = new property(6, 100, "Light Blue", new int[] {6, 12, 30, 90, 270, 400, 550}, 6, 50, 50);
        actionSquares chanceOne = new actionSquares(7, "Chance", 0);
        property vermontAvenue = new property(8, 100, "Light Blue", new int[] {6, 12, 30, 90, 270, 400, 550}, 6, 50, 50);
        property connecticutAvenue = new property(9, 120, "Light Blue", new int[] {8, 16, 40, 100, 300, 450, 600}, 8, 60, 50);
        actionSquares jailSquare = new actionSquares(10, "Jail", 0);
        property stCharlesPlace = new property(11, 140, "Pink", new int[] {10, 20, 50, 150, 450, 625, 750}, 10, 70, 100);
        //electric company
        property statesAvenue = new property(13, 140, "Pink", new int[] {10, 20, 50, 150, 450, 625, 750}, 10, 70, 100);
        property virginiaAvenue = new property(14, 160, "Pink", new int[] {12, 24, 60, 180, 500, 700, 900}, 12, 80, 100);
        //pennsylvania railroad
        property stJamesPlace = new property(16, 180, "Orange", new int[] {14, 28, 70, 200, 550, 750, 950}, 14, 90, 100);
        actionSquares communityChestTwo = new actionSquares(17, "Community Chest", 0);
        property tennesseeAvenue = new property(18, 180, "Orange", new int[] {14, 28, 70, 200, 550, 750, 950}, 14, 90, 100);
        property newYorkAvenue = new property(19, 200, "Orange", new int[] {16, 32, 80, 220, 600, 800, 1000}, 16, 100, 100);
        actionSquares freeParking = new actionSquares(20, "Free Parking", 0);
        property kentuckyAvenue = new property(21, 220, "Red", new int[] {18, 36, 90, 250, 700, 875, 1050}, 18, 110, 150);
        actionSquares chanceTwo = new actionSquares(22, "Chance", 0);
        property indianaAvenue = new property(23, 220, "Red", new int[] {18, 36, 90, 250, 700, 875, 1050}, 18, 110, 150);
        property illinoisAvenue = new property(24, 240, "Red", new int[] {20, 40, 100, 300, 750, 925, 1100}, 20, 120, 150);
        //b&o railroad
        property atlanticAvenue = new property(26, 260, "Yellow", new int[] {22, 44, 110, 330, 800, 975, 1150}, 22, 130, 150);
        property ventnorAvenue = new property(27, 260, "Yellow", new int[] {22, 44, 110, 330, 800, 975, 1150}, 22, 130, 150);
        //water works square
        property marvinGardens = new property(29, 280, "Yellow", new int[] {24, 48, 120, 360, 850, 1025, 1200}, 24, 140, 150);
        actionSquares goToJail = new actionSquares(30, "Go To Jail", 0);
        property pacificAvenue = new property(31, 300, "Green", new int[] {26, 52, 130, 390, 900, 1100, 1275}, 26, 150, 200);
        property northCarolinaAvenue = new property(32, 300, "Green", new int[] {26, 52, 130, 390, 900, 1100, 1275}, 26, 150, 200);
        actionSquares communityChestThree = new actionSquares(33, "Community Chest", 0);
        property pennsylvaniaAvenue = new property(34, 320, "Green", new int[] {28, 56, 150, 450, 1000, 1200, 1400}, 28, 160, 200);
        //short line railroad
        actionSquares chanceThree = new actionSquares(36, "Chance", 0);
        property parkPlace = new property(37, 350, "Dark Blue", new int[] {35, 70, 175, 500, 1100, 1300, 1500}, 35, 175, 200);
        actionSquares luxuryTax = new actionSquares(38, "Tax", 100);
        property boardwalk = new property(39, 400, "Dark Blue", new int[] {50, 100, 200, 600, 1400, 1700, 2000}, 50, 200, 200);

        ArrayList<square> board = new ArrayList<>();
        board.add(goSquare); board.add(mediterraneanAvenue); board.add(communityChestOne); board.add(balticAvenue); board.add(incomeTax);
        //board.add(readingRailroad);
        board.add(orientalAvenue); board.add(chanceOne); board.add(vermontAvenue); board.add(connecticutAvenue); board.add(jailSquare);
        board.add(stCharlesPlace); //board.add(electric); 
        board.add(statesAvenue); board.add(virginiaAvenue);
        //board.add(pennsylvaniaRailroad);
        board.add(stJamesPlace); board.add(communityChestTwo); board.add(tennesseeAvenue); board.add(newYorkAvenue); board.add(freeParking);
        board.add(kentuckyAvenue); board.add(chanceTwo); board.add(indianaAvenue); board.add(illinoisAvenue); 
        //board.add(railroad3);
        board.add(atlanticAvenue); board.add(ventnorAvenue); //board.add(water); 
        board.add(marvinGardens); board.add(goToJail);
        board.add(pacificAvenue); board.add(northCarolinaAvenue); board.add(communityChestThree); board.add(pennsylvaniaAvenue); 
        //board.add(railroad4);
        board.add(chanceThree); board.add(parkPlace); board.add(luxuryTax); board.add(boardwalk);
        

        try{
            while(!User.isBankrupt()){
                boolean again = User.Move();
                for(int i = 0; i < board.size(); i++){
                    if(board.get(i).getPosition() == User.getPosition()){
                        if (board.get(i) instanceof property){
                            property currentProperty = (property)(board.get(i));
                            if(currentProperty.getOwner() == null){
                                System.out.print("Would you like to purchase " + currentProperty.getName() + " for " + currentProperty.getCost() + " dollars?");
                                if(input.next().equals( "Y")){
                                    User.purchaseProperty(currentProperty);
                                    System.out.println("You bought " + currentProperty.getName() + ". You now have " + User.getMoney() + " dollars left.");
                                }
                            } else{
                                User.payRent(currentProperty.getCurRent(), currentProperty.getOwner());
                            }
                        }
                        else{
                            actionSquares currentSquare = (actionSquares)board.get(i);
                            if(currentSquare.getActionType() == "Tax"){
                                User.setMoney(User.getMoney() - currentSquare.getAmount());
                            }
                        }
                    }
                }
                if (again){
                    continue;
                }

            }
        } catch (Exception e){
        }
    }
}
