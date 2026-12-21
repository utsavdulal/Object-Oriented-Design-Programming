
package Workshop3;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Name n = new Name("Apekshya", "Subedi");

        xxxCompetitor c = new xxxCompetitor(
            2004, n, "Beginner", "Nepal"
        );

        System.out.println("ID: " + c.getCompetitorId());
        System.out.println("Name: " + c.getName());
        System.out.println("Level: " + c.getLevel());
        System.out.println("Country: " + c.getCountry());

        c.setLevel("Itahari");

        xxxCompetitor advanced =
            new advancedCompetitor(2005, n, "Nepal");

        System.out.println("Overall Score: " +
                           advanced.getOverallScore());

        System.out.println("Average Score: " +
                           advanced.getOverallScore(80, 90));

        System.out.println("Weighted Score: " +
                           advanced.getOverallScore(90, 80, 0.6));

        competitionRules rules = new competitionRules();
        rules.displayRules();

        // Task 8: Upcasting

        xxxCompetitor c1 =
            new advancedCompetitor(2006, n, "Nepal");

        System.out.println("Upcasting Score: " +
                           c1.getOverallScore());


        competitor archery = new archeryCompetitor();

        System.out.println("Archery Score: " +
                           archery.getOverallScore());

      
        ArrayList<competitor> competitors = new ArrayList<>();

        competitors.add(new archeryCompetitor());
        competitors.add(new esportsCompetitor());
        competitors.add(new shootingCompetitor());

        for (competitor comp : competitors) {
            if (comp instanceof archeryCompetitor) {
                ((archeryCompetitor) comp).getFullDetails();
            }
            else if (comp instanceof esportsCompetitor) {
                ((esportsCompetitor) comp).getFullDetails();
            }
            else if (comp instanceof shootingCompetitor) {
                ((shootingCompetitor) comp).getFullDetails();
            }
        }

    }
}
