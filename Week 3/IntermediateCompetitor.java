package Workshop;


public class IntermediateCompetitor extends XXXCompetitor {

    public IntermediateCompetitor(int competitorID, Name name, String country) {
        super(competitorID, name, "Intermediate", country);
    }

    @Override
    public double getOverallScore() {
        return 75.0;
    }
}
