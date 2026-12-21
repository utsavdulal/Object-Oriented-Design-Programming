package Workshop3;

public class shootingCompetitor extends competitor {

    @Override
    public double getOverallScore() {
        return 80;
    }

    public void getFullDetails() {
        System.out.println("Shooting Competitor - Score: " + getOverallScore());
    }

}
