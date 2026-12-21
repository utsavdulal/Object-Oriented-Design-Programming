
package Workshop3;

public class xxxCompetitor {

	private final int competitorID;
    private Name name;
    private String level;
    private String country;

    public xxxCompetitor(int id, Name name, String level, String country) {
        this.competitorID = id;
        this.name = name;
        setLevel(level);
        this.country = country;
    }

    

    public void setLevel(String level) {
        if (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced")) {
            this.level = level;
        } else {
            System.out.println("Invalid Level");
        }
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getCompetitorId() {
        return competitorID;
    }

    public Name getName() {
        return name;
    }

    public String getLevel() {
        return level;
    }

    public String getCountry() {
        return country;
    }

    public double getOverallScore() {
        return 0;
    }
    public double getOverallScore(double score1, double score2) {
        return (score1 + score2) / 2;
    }


    public double getOverallScore(double practical, double theory, double practicalWeight) {
        return (practical * practicalWeight) +
               (theory * (1 - practicalWeight));
    }
}

