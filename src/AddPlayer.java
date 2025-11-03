import java.util.Scanner;

public class AddPlayer {

    private final PlayerStorage playerStorage;

    public AddPlayer(PlayerStorage playerStorage) {
        this.playerStorage = playerStorage;
    }


    public void addingPlayer() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter player's first name: ");
        String firstName = scanner.nextLine();

        System.out.println("Enter player's last name: ");
        String lastName = scanner.nextLine();

        System.out.println("Enter player's nationality ");
        String nationality = scanner.nextLine();

        System.out.println("Enter player's age ");
        String ageInput = scanner.nextLine();
        int age = Integer.parseInt(ageInput);

        System.out.println("Enter player's position ");
        String position = scanner.nextLine();

        System.out.println("Enter player's team ");
        String team = scanner.nextLine();

        Player newPlayer = new Player(firstName, lastName, age, nationality, team, position);
        playerStorage.addPlayer(newPlayer);


    }



}
