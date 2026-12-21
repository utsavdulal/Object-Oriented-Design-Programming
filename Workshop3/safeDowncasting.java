package Workshop3;
import java.util.ArrayList;
public class safeDowncasting {
	 public static void main(String[] args) {

	        ArrayList<competitor> list = new ArrayList<>();

	        for (competitor c : list) {

	            if (c instanceof archeryCompetitor) {

	                archeryCompetitor a =
	                    (archeryCompetitor) c;

	                System.out.println("Archery Competitor");

	            } else if (c instanceof esportsCompetitor) {

	                esportsCompetitor e =
	                    (esportsCompetitor) c;

	                System.out.println("Game: " + e.getGamePlayed());

	            } else if (c instanceof shootingCompetitor) {

	                shootingCompetitor s =
	                    (shootingCompetitor) c;

	                System.out.println("Shooting Competitor");
	            }
	        }
	    }
	}

