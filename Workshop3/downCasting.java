package Workshop3;

public class downCasting {
	public static void main(String[] args) {

        Name n = new Name("Pratikshya", "Raut");

        xxxCompetitor c = new advancedCompetitor(
            2005, n, "Nepal"
        );

        System.out.println("Overall Score: " + c.getOverallScore());

        
        advancedCompetitor ac = (advancedCompetitor) c;

      
        ac.extraTraining();
    }
}

