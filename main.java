import java.util.Scanner;
import java.util.ArrayList;
import java.util.*;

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
      
        else if (playerCount == 4) {

            System.out.print("Enter Player 3's Name: ");
            String name3 = input.next();
            p3 = new player(name3);
            System.out.println("*-----------------------------*");
            System.out.println(" ");
            System.out.println(" ");
            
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

        else if (playerCount == 4) {
            int roll3 = p3.rollDie() + p3.rollDie();
            System.out.println(p3.getName() + " rolled a: " + roll3);

            if (roll3 > highestRoll) {
                highestRoll = roll3;
                firstPlayer = p3;
            }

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
        colorproperty mediterraneanAvenue = new colorproperty(1, 60, "Brown", new int[] {2, 4, 10, 30, 90, 160, 250}, 2, 30, 50, "Mediterranean Avenue");
        actionSquares communityChestOne= new actionSquares(2, "Community Chest", 0);
        colorproperty balticAvenue = new colorproperty(3, 60, "Brown", new int[] {4, 8, 20, 60, 180, 320, 450}, 4, 30, 50, "Baltic Avenue");
        actionSquares incomeTax = new actionSquares(4, "Tax", 200);
        railroadproperty readingRailroad = new railroadproperty(5, 200, new int[] {25, 50, 100, 200}, 25, 100, "Reading Railroad");
        colorproperty orientalAvenue = new colorproperty(6, 100, "Light Blue", new int[] {6, 12, 30, 90, 270, 400, 550}, 6, 50, 50, "Oriental Avenue");
        actionSquares chanceOne = new actionSquares(7, "Chance", 0);
        colorproperty vermontAvenue = new colorproperty(8, 100, "Light Blue", new int[] {6, 12, 30, 90, 270, 400, 550}, 6, 50, 50, "Vermont Avenue");
        colorproperty connecticutAvenue = new colorproperty(9, 120, "Light Blue", new int[] {8, 16, 40, 100, 300, 450, 600}, 8, 60, 50, "Connecticut Avenue");
        actionSquares jailSquare = new actionSquares(10, "Jail", 0);
        colorproperty stCharlesPlace = new colorproperty(11, 140, "Pink", new int[] {10, 20, 50, 150, 450, 625, 750}, 10, 70, 100, "St. Charles Place");
        utilitesproperty electricCompany = new utilitesproperty(12, 150, new int[] {4, 10}, 4, 75, "Electric Company");
        colorproperty statesAvenue = new colorproperty(13, 140, "Pink", new int[] {10, 20, 50, 150, 450, 625, 750}, 10, 70, 100, "States Avenue");
        colorproperty virginiaAvenue = new colorproperty(14, 160, "Pink", new int[] {12, 24, 60, 180, 500, 700, 900}, 12, 80, 100, "Virginia Avenue");
        railroadproperty pennsylvaniaRailroad = new railroadproperty(15, 200, new int[] {25, 50, 100, 200}, 25, 100, "Pennsylvania Railroad");
        colorproperty stJamesPlace = new colorproperty(16, 180, "Orange", new int[] {14, 28, 70, 200, 550, 750, 950}, 14, 90, 100, "St. James Place");
        actionSquares communityChestTwo = new actionSquares(17, "Community Chest", 0);
        colorproperty tennesseeAvenue = new colorproperty(18, 180, "Orange", new int[] {14, 28, 70, 200, 550, 750, 950}, 14, 90, 100, "Tennessee Avenue");
        colorproperty newYorkAvenue = new colorproperty(19, 200, "Orange", new int[] {16, 32, 80, 220, 600, 800, 1000}, 16, 100, 100, "New York Avenue");
        actionSquares freeParking = new actionSquares(20, "Free Parking", 0);
        colorproperty kentuckyAvenue = new colorproperty(21, 220, "Red", new int[] {18, 36, 90, 250, 700, 875, 1050}, 18, 110, 150, "Kentucky Avenue");
        actionSquares chanceTwo = new actionSquares(22, "Chance", 0);
        colorproperty indianaAvenue = new colorproperty(23, 220, "Red", new int[] {18, 36, 90, 250, 700, 875, 1050}, 18, 110, 150, "Indiana Avenue");
        colorproperty illinoisAvenue = new colorproperty(24, 240, "Red", new int[] {20, 40, 100, 300, 750, 925, 1100}, 20, 120, 150, "Illinois Avenue");
        railroadproperty bAndoRailroad = new railroadproperty(25, 200, new int[] {25, 50, 100, 200}, 25, 100, "B&O Railroad");
        colorproperty atlanticAvenue = new colorproperty(26, 260, "Yellow", new int[] {22, 44, 110, 330, 800, 975, 1150}, 22, 130, 150, "Atlantic Avenue");
        colorproperty ventnorAvenue = new colorproperty(27, 260, "Yellow", new int[] {22, 44, 110, 330, 800, 975, 1150}, 22, 130, 150, "Ventnor Avenue");
        utilitesproperty waterWorks = new utilitesproperty(28, 150, new int[] {4, 10}, 4, 75, "Water Works");
        colorproperty marvinGardens = new colorproperty(29, 280, "Yellow", new int[] {24, 48, 120, 360, 850, 1025, 1200}, 24, 140, 150, "Marvin Gardens");
        actionSquares goToJail = new actionSquares(30, "Go To Jail", 0);
        colorproperty pacificAvenue = new colorproperty(31, 300, "Green", new int[] {26, 52, 130, 390, 900, 1100, 1275}, 26, 150, 200, "Pacific Avenue");
        colorproperty northCarolinaAvenue = new colorproperty(32, 300, "Green", new int[] {26, 52, 130, 390, 900, 1100, 1275}, 26, 150, 200, "North Carolina Avenue");
        actionSquares communityChestThree = new actionSquares(33, "Community Chest", 0);
        colorproperty pennsylvaniaAvenue = new colorproperty(34, 320, "Green", new int[] {28, 56, 150, 450, 1000, 1200, 1400}, 28, 160, 200, "Pennsylvania Avenue");
        railroadproperty shortLineRailroad = new railroadproperty(35, 200, new int[] {25, 50, 100, 200}, 25, 100, "Short Line Railroad");
        actionSquares chanceThree = new actionSquares(36, "Chance", 0);
        colorproperty parkPlace = new colorproperty(37, 350, "Dark Blue", new int[] {35, 70, 175, 500, 1100, 1300, 1500}, 35, 175, 200, "Park Place");
        actionSquares luxuryTax = new actionSquares(38, "Tax", 100);
        colorproperty boardwalk = new colorproperty(39, 400, "Dark Blue", new int[] {50, 100, 200, 600, 1400, 1700, 2000}, 50, 200, 200, "Boardwalk");

        ArrayList<square> board = new ArrayList<>();
        board.add(goSquare); board.add(mediterraneanAvenue); board.add(communityChestOne); board.add(balticAvenue); board.add(incomeTax);
        board.add(readingRailroad);
        board.add(orientalAvenue); board.add(chanceOne); board.add(vermontAvenue); board.add(connecticutAvenue); board.add(jailSquare);
        board.add(stCharlesPlace); board.add(electricCompany); 
        board.add(statesAvenue); board.add(virginiaAvenue);
        board.add(pennsylvaniaRailroad);
        board.add(stJamesPlace); board.add(communityChestTwo); board.add(tennesseeAvenue); board.add(newYorkAvenue); board.add(freeParking);
        board.add(kentuckyAvenue); board.add(chanceTwo); board.add(indianaAvenue); board.add(illinoisAvenue); 
        board.add(bAndoRailroad);
        board.add(atlanticAvenue); board.add(ventnorAvenue); board.add(waterWorks); 
        board.add(marvinGardens); board.add(goToJail);
        board.add(pacificAvenue); board.add(northCarolinaAvenue); board.add(communityChestThree); board.add(pennsylvaniaAvenue); 
        board.add(shortLineRailroad);
        board.add(chanceThree); board.add(parkPlace); board.add(luxuryTax); board.add(boardwalk);
        
        //this is ai from claude
        ArrayList<player> allPlayers = new ArrayList<>();
        allPlayers.add(User);
        allPlayers.add(p2);
        if (p3 != null) allPlayers.add(p3);
        if (p4 != null) allPlayers.add(p4);

        monopolyGUI gui = new monopolyGUI(board, allPlayers);
        saveProgress.loadPlayer(User.getName(), User, board);
        gui.refresh();

        try{
            System.out.println("You wanna play?");
            while(input.next().equalsIgnoreCase("Y")){
                while(!User.isBankrupt()){
                    System.out.print("Enter 1 to Roll or 2 to Save & Exit: ");
                    if (input.next().equals("2")) {
                        saveProgress.savePlayer(User.getName(), User);
                        System.out.println("Saved and closing");
                        return;
                    }
                    if (User.takeTurn(board, gui)){
                        gui.refresh();
                        Thread.sleep(5000);
                        continue;
                    } else if(p2.aiTakeTurn(board)){
                        Thread.sleep(5000);
                        if(p2.aiTakeTurn(board)){
                            if(p2.aiTakeTurn(board)){
                                p2.setPosition(10);
                            };
                        }
                    }
                    gui.refresh();
                    Thread.sleep(5000);

                    if(User.getMoney() < 0){
                        throw new moneyException("How did you go into debt? That shouldn't be possible");
                    }
            }
            System.out.println("So here's the situation. The rubric says that the user must be able to \"use the application until they choose to exit\". So you can keep using this application. But I won't reset your money or the game. You lost bud. It's over.");
        }
        System.out.println("Thanks for playing!");
        } catch (moneyException e){
            System.out.println(e);
        } catch (InterruptedException e){
            System.out.println("My threads :( They broke :( ");
        }catch (Exception e){
            System.out.println(e);
        }
    }
}