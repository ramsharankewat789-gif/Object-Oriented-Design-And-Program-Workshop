
package Workshop;

public class StaticFinalMain {

    public static void main(String[] args) {

        Name name1 = new Name("Ram", "Kewat");

        AdvancedCompetitor competitor =
            new AdvancedCompetitor(101, name1, "Nepal");

        // Display competitor ID
        System.out.println("Competitor ID: "
                + competitor.getCompetitorID());

        // Task 7: Display competition rules
        CompetitionRules rules = new CompetitionRules();

        System.out.println();

        rules.displayRules();

        // Task 6: Attempt to change competitor ID
        // competitor.setCompetitorID(102);
        // This causes a compilation error because
        // competitorID is final and has no setter.
    }
}
