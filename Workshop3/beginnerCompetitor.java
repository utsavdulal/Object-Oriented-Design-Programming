
package Workshop3;

public class beginnerCompetitor extends xxxCompetitor {

    public beginnerCompetitor(int id, Name name, String country) {
        super(id, name, "Beginner", country);
    }

    @Override
    public double getOverallScore() {
        return 40;
    }
}
