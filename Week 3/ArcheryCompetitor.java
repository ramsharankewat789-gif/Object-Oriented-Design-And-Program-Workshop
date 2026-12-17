
package Workshop;

public class ArcheryCompetitor extends Competitor {

    public ArcheryCompetitor(int competitorID, String name) {
        super(competitorID, name);
    }

    @Override
    public double getOverallScore() {
        return 85.0;
    }

    public void displayArcheryDetails() {
        System.out.println("This competitor participates in Archery.");
    }
}
