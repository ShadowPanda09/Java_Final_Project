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
      
          if (playerCount == 4) {
        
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

        else if (playerCount == 3) {
            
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
            
            System.out.print("Enter Player 3's Name: ");
            String name3 = input.next();
            p3 = new player(name3);
            System.out.println("*-----------------------------*");
            System.out.println(" ");
            System.out.println(" ");
        }

        else if (playerCount == 2) {
            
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
        }

      

      // Rolling the Dice //
      if (playerCount == 4)

      input.close();
    }
}
