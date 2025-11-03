import java.util.List;

public class ViewPlayers {
    private PlayerStorage playerStorage;

    public ViewPlayers(PlayerStorage playerStorage) {
        this.playerStorage = playerStorage;
    }

    public void displayAllPlayers() {
        List<Player> allPlayers = playerStorage.getAllPlayers();

        if (allPlayers.isEmpty()) {
            System.out.println("No players found in the system.");
            return;
        }

        System.out.println("\n=== PLAYER ROSTER ===");
        for (Player player : allPlayers) {
            System.out.println("Name: " + player.getPlayerName() + " " + player.getPlayerLastName() +
                    " | Age: " + player.getPlayerAge() +
                    " | Position: " + player.getPlayerPosition() +
                    " | Team: " + player.getPlayerTeam());
        }
        System.out.println("===================");
    }

    public void displayPlayersByTeam(String teamName) {
        List<Player> allPlayers = playerStorage.getAllPlayers();
        boolean foundAny = false;

        System.out.println("\n=== PLAYERS ON TEAM: " + teamName + " ===");

        for (Player player : allPlayers) {
            if (player.getPlayerTeam().equalsIgnoreCase(teamName)) {
                foundAny = true;
                System.out.println("Name: " + player.getPlayerName() + " " + player.getPlayerLastName() +
                        " | Age: " + player.getPlayerAge() +
                        " | Position: " + player.getPlayerPosition() +
                        " | Team: " + player.getPlayerTeam());
            }
        }

        if (!foundAny) {
            System.out.println("No players found on team: " + teamName);
        }

        System.out.println("===================");
    }

    public void displayPlayersByName(String playerName) {
        List<Player> allPlayers = playerStorage.getAllPlayers();
        boolean foundAny = false;

        System.out.println("\n=== PLAYER NAMES: " + playerName + " ===");

        for (Player player : allPlayers) {
            if (player.getPlayerName().equalsIgnoreCase(playerName)) {
                foundAny = true;
                System.out.println("Name: " + player.getPlayerName() + " " + player.getPlayerLastName() +
                        " | Age: " + player.getPlayerAge() +
                        " | Position: " + player.getPlayerPosition() +
                        " | Team: " + player.getPlayerTeam());
            }
            }

        if (!foundAny) {
            System.out.println("No players found with this name: " + playerName);}

            System.out.println("=====================");
        }




    public void displayPlayersByPosition(String position) {
        List<Player> allPlayers = playerStorage.getAllPlayers();
        boolean foundAny = false;

        System.out.println("\n=== PLAYER POSITIONS: " + position + " ===");
        for (Player player : allPlayers) {
            if (player.getPlayerPosition().equalsIgnoreCase(position)) {
                foundAny = true;
                System.out.println("Name: " + player.getPlayerName() + " " + player.getPlayerLastName() +
                        " | Age: " + player.getPlayerAge() +
                        " | Position: " + player.getPlayerPosition() +
                        " | Team: " + player.getPlayerTeam());
            }
        }
        if (!foundAny) {
            System.out.println("No players found with this position: " + position);

            System.out.println("=====================");
        }
    }
    public void displayPlayersByAge(int age) {
        List<Player> allPlayers = playerStorage.getAllPlayers();
        boolean foundAny = false;
        System.out.println("\n=== PLAYERS AGED: " + age + " ===");

        for(Player player : allPlayers){
            if(player.getPlayerAge() == age){
                foundAny = true;
                System.out.println("Name: " + player.getPlayerName() + " " + player.getPlayerLastName() +
                        " | Age: " + player.getPlayerAge() +
                        " | Position: " + player.getPlayerPosition() +
                        " | Team: " + player.getPlayerTeam());
            }
        }

        if (!foundAny) {
            System.out.println("No players found aged: " + age);
        }

        System.out.println("===================");
    }
    public void displayPlayersByNationality(String nationality) {
        List<Player> allPlayers = playerStorage.getAllPlayers();
        boolean foundAny = false;

        System.out.println("\n=== PLAYERS FROM: " + nationality + " ===");

        for(Player player : allPlayers){
            if(player.getPlayerNationality().equalsIgnoreCase(nationality)){
                foundAny = true;
                System.out.println("Name: " + player.getPlayerName() + " " + player.getPlayerLastName() +
                        " | Age: " + player.getPlayerAge() +
                        " | Position: " + player.getPlayerPosition() +
                        " | Team: " + player.getPlayerTeam());
            }
        }

        if (!foundAny) {
            System.out.println("No players found from: " + nationality);
        }

        System.out.println("===================");
    }
    public void displayNumberedPlayers() {
        List<Player> allPlayers = playerStorage.getAllPlayers();

        if (allPlayers.isEmpty()) {
            System.out.println("No players found in the system.");
            return;
        }

        System.out.println("\n=== PLAYER LIST ===");
        for (int i = 0; i < allPlayers.size(); i++) {
            Player player = allPlayers.get(i);
            System.out.println((i + 1) + ". " + player.getPlayerName() + " " + player.getPlayerLastName() +
                    " - " + player.getPlayerTeam());
        }
        System.out.println("===================");
    }




    }
