package Workshop;


public class BeginnerCompetitor extends XXXCompetitor {

    public BeginnerCompetitor(int competitorID, Name name, String country) {
        super(competitorID, name, "Beginner", country);
    }

    @Override
    public double getOverallScore() {
        return 50.0;
    }
}

