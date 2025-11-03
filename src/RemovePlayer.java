import java.util.List;
import java.util.Scanner;

public class RemovePlayer {
    private ViewPlayers viewPlayers;
    private PlayerStorage playerStorage;
    public RemovePlayer(ViewPlayers viewPlayers, PlayerStorage playerStorage) {
        this.viewPlayers = viewPlayers;
        this.playerStorage = playerStorage;
    }

    public void RemovingPlayer() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose a player to remove");
        viewPlayers.displayNumberedPlayers();
        String numberInList = scanner.nextLine();

        try {
            int playerChoice = Integer.parseInt(numberInList);
            int arrayIndex = playerChoice - 1;

            List<Player> allPlayers = playerStorage.getAllPlayers();
            if (arrayIndex >= 0 && arrayIndex < allPlayers.size()) {
                Player playerToRemove = allPlayers.get(arrayIndex);
                String playerName = playerToRemove.getPlayerName() + " " + playerToRemove.getPlayerLastName();

                playerStorage.removePlayerByIndex(arrayIndex);
                System.out.println("Player " + playerName + " successfully removed!");
            } else {
                System.out.println("Invalid choice. Please enter a valid number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }


    }




