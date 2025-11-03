import java.util.Scanner;

public class SearchPlayer {
    private ViewPlayers viewPlayers;

    public SearchPlayer(ViewPlayers viewPlayers) {
        this.viewPlayers = viewPlayers;
    }





    public void searchDisplay(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n===== SEARCH PLAYERS =====");
        System.out.println("1. Search by Name: ");
        System.out.println("2. Search by Age: ");
        System.out.println("3. Search by Position: ");
        System.out.println("4. Search by Team: ");
        System.out.println("5. Search by Nationality: ");
        System.out.println("==========================");
        System.out.println("Please enter your choice (1-5):");


        String ChooseNumber = scanner.nextLine();
        if (ChooseNumber.equals("1")) {
            System.out.println("Enter player name: ");
            String playerName = scanner.nextLine();
            viewPlayers.displayPlayersByName(playerName);
        } else if (ChooseNumber.equals("2")) {
            System.out.println("Enter player age: ");
            int playerAge = scanner.nextInt();
            viewPlayers.displayPlayersByAge(playerAge);

        } else if (ChooseNumber.equals("3")) {
            System.out.println("Enter player position: ");
            String playerPosition = scanner.nextLine();
            viewPlayers.displayPlayersByPosition(playerPosition);

        } else if (ChooseNumber.equals("4")) {
            System.out.println("Which team would you like to search?");
            String ChooseTeam = scanner.nextLine();
            viewPlayers.displayPlayersByTeam(ChooseTeam);


        } else if (ChooseNumber.equals("5")) {
            System.out.println("Which Nationality would you like to search?");
            String ChooseNationality = scanner.nextLine();
            viewPlayers.displayPlayersByNationality(ChooseNationality);
        }





    }
}
