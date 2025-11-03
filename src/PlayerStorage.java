import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerStorage {

    List<Player> players = new ArrayList<Player>();

    public void addPlayer(Player player) {
        players.add(player);
    }

    public List<Player> getAllPlayers() {
        return players;
    }
    public boolean removePlayerByIndex(int index) {
        if (index >= 0 && index < players.size()) {
            players.remove(index);
            return true;
        }
        return false;
    }
    public void saveToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Player player : players) {
                writer.println(player.getPlayerName() + "," +
                        player.getPlayerLastName() + "," +
                        player.getPlayerAge() + "," +
                        player.getPlayerNationality() + "," +
                        player.getPlayerTeam() + "," +
                        player.getPlayerPosition());
            }
            System.out.println("Players saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            players.clear();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    String name = parts[0];
                    String lastName = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    String nationality = parts[3];
                    String team = parts[4];
                    String position = parts[5];

                    Player player = new Player(name, lastName, age, nationality, team, position);
                    players.add(player);
                }
            }
            System.out.println("Players loaded successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("No saved file found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }



}
