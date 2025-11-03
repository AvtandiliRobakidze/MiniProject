public class Main {
    public static void main(String[] args) {
        PlayerStorage storage = new PlayerStorage();

        storage.loadFromFile("players.txt");

        if (storage.getAllPlayers().isEmpty()) {
            Player messi = new Player("Lionel", "Messi", 36, "Argentina", "Inter Miami", "Right Wing");
            storage.addPlayer(messi);
            Player neymar = new Player("Neymar", "Jr", 33, "Brazil", "Santos Fc", "Left Wing");
            storage.addPlayer(neymar);
            Player ronaldo = new Player("Cristiano", "Ronaldo", 41, "Portugal", "Al Nssr", "Striker");
            storage.addPlayer(ronaldo);

        }

        Menu menu = new Menu(storage);
        menu.startProgram();


        storage.saveToFile("players.txt");
    }
}