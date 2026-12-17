
package Workshop;

public class AdvancedCompetitor extends XXXCompetitor {

    public AdvancedCompetitor(int competitorID, Name name, String country) {
        super(competitorID, name, "Advanced", country);
    }

    @Override
    public double getOverallScore() {
        return 95.0;
    }

    // Task 11: Child-specific method
    public void extraTraining() {
        System.out.println("Advanced competitor is attending extra training.");
    }
}
