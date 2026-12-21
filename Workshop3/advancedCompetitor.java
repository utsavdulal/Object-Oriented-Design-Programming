
package Workshop3;

public class advancedCompetitor extends xxxCompetitor {

    public advancedCompetitor(int id, Name name, String country) {
        super(id, name, "Advanced", country);
    }

    public void extraTraining() {
        System.out.println("Advanced extra training!");
    }

    @Override
    public double getOverallScore() {
        return 95;
    }
}
