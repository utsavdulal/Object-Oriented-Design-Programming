
package Workshop3;

public class archeryCompetitor extends competitor {

    @Override
    public double getOverallScore() {
        return 90;
    }

    public void practiceArchery() {
        System.out.println("Practicing Archery!");
    }

   
    public void getFullDetails() {
        System.out.println("Archery Competitor - Score: " + getOverallScore());
    }

}
