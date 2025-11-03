import java.util.Scanner;

public class Menu {
    private PlayerStorage playerStorage;
    private AddPlayer addPlayer;
    private ViewPlayers viewPlayers;
    private SearchPlayer searchPlayer;
    private RemovePlayer removePlayer;
    private Scanner scanner;

    public Menu(PlayerStorage playerStorage) {
        this.playerStorage = playerStorage;
        this.viewPlayers = new ViewPlayers(playerStorage);
        this.addPlayer = new AddPlayer(playerStorage);
        this.searchPlayer = new SearchPlayer(viewPlayers);
        this.removePlayer = new RemovePlayer(viewPlayers, playerStorage);
        this.scanner = new Scanner(System.in);
    }

    public void startProgram() {
        titleScreen();

        boolean running = true;
        while (running) {
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addPlayer.addingPlayer();
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                    titleScreen();
                    break;
                case "2":
                    viewPlayers.displayAllPlayers();
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                    titleScreen();
                    break;
                case "3":
                    searchPlayer.searchDisplay();
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                    titleScreen();
                    break;
                case "4":
                    removePlayer.RemovingPlayer();
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                    titleScreen();
                    break;
                case "5":
                    System.out.println("Thank you for using World Of Football!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-5.");
                    break;
            }
        }
    }

    public void titleScreen() {
        System.out.println("\n===== World Of Football =====");
        System.out.println("1. Add player");
        System.out.println("2. View All Players");
        System.out.println("3. Search player");
        System.out.println("4. Remove player");
        System.out.println("5. Exit");
        System.out.println("Please enter your choice (1-5):");
    }
}