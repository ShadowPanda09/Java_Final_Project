import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        player User = new player("User");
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
    }
}
