import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        player User = new player("User");
        player p1 = null;
        player p2 = null;
        player p3 = null;
        player p4 = null;
        property Boardwalk = new property(39, 500, "Dark Blue", new int[] {50, 100, 200, 600, 1400, 1700, 2000}, 50, 200, 200);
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
        p1 = new player(name1);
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

        int roll1 = p1.rollDie() + p1.rollDie();
        System.out.println(p1.getName() + " rolled a: " + roll1);

        int roll2 = p2.rollDie() + p2.rollDie();
        System.out.println(p2.getName() + " rolled a: " + roll2);

        int highestRoll = roll1;
        player firstPlayer = p1;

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

      input.close();
    }
}
