package Workshop3;

public class esportsCompetitor  extends competitor {

    @Override
    public double getOverallScore() {
        return 85;
    }

    public String getGamePlayed() {
        return "PUBG";
    }

    public void displayGame() {
        System.out.println("Game: " + getGamePlayed());
    }

    public void getFullDetails() {
        System.out.println("Esports Competitor - Game: " + getGamePlayed());
    }
}
