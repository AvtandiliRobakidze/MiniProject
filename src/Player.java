public class Player {
    private String playerName;
    private String playerLastName;
    private int playerAge;
    private String playerNationality;
    private String playerTeam;
    private String playerPosition;

    public Player(String playerName, String playerLastName, int playerAge, String playerNationality,
                  String playerTeam, String playerPosition) {
        this.playerName = playerName;
        this.playerLastName = playerLastName;
        this.playerAge = playerAge;
        this.playerNationality = playerNationality;
        this.playerTeam = playerTeam;
        this.playerPosition = playerPosition;
    }



    public String getPlayerPosition() {
        return playerPosition;
    }

    public void setPlayerPosition(String playerPosition) {
        this.playerPosition = playerPosition;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getPlayerLastName() {
        return playerLastName;
    }

    public void setPlayerLastName(String playerLastName) {
        this.playerLastName = playerLastName;
    }

    public int getPlayerAge() {
        return playerAge;
    }

    public void setPlayerAge(int playerAge) {
        this.playerAge = playerAge;
    }

    public String getPlayerNationality() {
        return playerNationality;
    }

    public void setPlayerNationality(String playerNationality) {
        this.playerNationality = playerNationality;
    }

    public String getPlayerTeam() {
        return playerTeam;
    }

    public void setPlayerTeam(String playerTeam) {
        this.playerTeam = playerTeam;
    }
}
