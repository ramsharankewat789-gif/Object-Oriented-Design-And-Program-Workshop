
package Workshop;

public class Competitor {

    private int competitorID;
    private String name;

    public Competitor(int competitorID, String name) {
        this.competitorID = competitorID;
        this.name = name;
    }

    public double getOverallScore() {
        return 0.0;
    }

    public String getFullDetails() {
        return "Competitor ID: " + competitorID +
               ", Name: " + name;
    }
}
