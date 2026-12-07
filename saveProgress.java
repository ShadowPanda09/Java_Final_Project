import java.io.*;
import java.util.*;

public class saveProgress {
    private static final String FILE_NAME = "monopoly_saves.txt";

    // returns true if valid and false if empty or has a '|'
    public static boolean isValidUserId(String userId) {
        if (userId == null || userId.trim().isEmpty() || userId.contains("|")) {
            System.out.println("Invalid User ID: ID cannot be empty or contain '|'.");
            return false;
        }
        return true;
    }


    // loads player data if userId exists otherwise false
    public static boolean loadPlayer(String userId, player p, ArrayList<square> board) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No save file found for " + userId + ".");
            return false;
        }

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 4 && parts[0].equals(userId)) {
                    p.setName(parts[0]);
                    p.setMoney(Integer.parseInt(parts[1]));
                    p.setPosition(Integer.parseInt(parts[2]));

                    // Restore owned properties by board pos
                    if (!parts[3].isEmpty()) {
                        String[] propPositions = parts[3].split(",");
                        for (String posStr : propPositions) {
                            int pos = Integer.parseInt(posStr);
                            square s = board.get(pos);
                            if (s instanceof property) {
                                property prop = (property) s;
                                prop.setOwner(p);
                                p.getProperties().add(prop);
                            }
                        }
                    }
                    Collections.sort(p.getProperties());
                    System.out.println("Welcome back, " + userId + "! Loaded $" + p.getMoney()
                            + " at position " + p.getPosition() + " with " + p.getProperties().size() + " properties.");
                    return true;
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading save file: " + e.getMessage());
        }

        System.out.println("No saved data found for " + userId + ". Starting a new profile.");
        return false;
    }

    // updates/adds user's record and writes file on exit
    // updates or adds the user's record and writes the file on exit
    public static void savePlayer(String userId, player p) {
        List<String> lines = new ArrayList<>();
        File file = new File(FILE_NAME);

        // Read existing users so we don't overwrite other profiles
        if (file.exists()) {
            try (Scanner fileScanner = new Scanner(file)) {
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    if (!line.startsWith(userId + "|")) {
                        lines.add(line);
                    }
                }
            } catch (Exception e) {
                System.out.println("Error reading existing saves: " + e.getMessage());
            }
        }

        // Sort properties using compareTo() before saving
        Collections.sort(p.getProperties());
        StringBuilder propList = new StringBuilder();
        for (int i = 0; i < p.getProperties().size(); i++) {
            propList.append(p.getProperties().get(i).getPosition());
            if (i < p.getProperties().size() - 1) propList.append(",");
        }

        lines.add(userId + "|" + p.getMoney() + "|" + p.getPosition() + "|" + propList);

        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (String l : lines) {
                out.println(l);
            }
            System.out.println("Game saved for " + userId + "!");
        } catch (IOException e) {
            System.out.println("Failed to save game: " + e.getMessage());
        }
    }
}
