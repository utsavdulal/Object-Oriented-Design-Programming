
package Workshop3;

public class intermediateCompetitor extends xxxCompetitor {

    public intermediateCompetitor(int id, Name name, String country) {
        super(id, name, "Intermediate", country);
    }

    @Override
    public double getOverallScore() {
        return 70;
    }
}
