
package Workshop;

import java.util.ArrayList;

public class CastingMain {

    public static void main(String[] args) {

        // Task 8: Upcasting
        System.out.println("TASK 8: UPCASTING");
        System.out.println("------------------");

        XXXCompetitor advancedRef = new AdvancedCompetitor(
            100, new Name("Ram", "Kewat"), "Nepal"
        );

        System.out.println("Overall Score: " +
                advancedRef.getOverallScore());

        // Only methods declared in XXXCompetitor
        // can be directly accessed through this reference.


        // Task 9: Archery Competitor
        System.out.println("\nTASK 9: ARCHERY COMPETITOR");
        System.out.println("--------------------------");

        Competitor c1 = new ArcheryCompetitor(101, "Ram");

        System.out.println("Overall Score: " +
                c1.getOverallScore());

        // Child-specific methods cannot be accessed directly
        // through a Competitor reference.

        // c1.displayArcheryDetails();

        ArcheryCompetitor a1 = (ArcheryCompetitor) c1;

        a1.displayArcheryDetails();


        // Task 10: ArrayList and Polymorphism
        System.out.println("\nTASK 10: ARRAYLIST AND POLYMORPHISM");
        System.out.println("-----------------------------------");

        Competitor c2 = new ArcheryCompetitor(102, "Sita");
        Competitor c3 = new EsportsCompetitor(103, "Hari", "Valorant");
        Competitor c4 = new ShootingCompetitor(104, "Ravi");

        ArrayList<Competitor> competitors = new ArrayList<>();

        competitors.add(c2);
        competitors.add(c3);
        competitors.add(c4);

        for (Competitor competitor : competitors) {

            System.out.println(competitor.getFullDetails());

            System.out.println("Overall Score: " +
                    competitor.getOverallScore());
        }


        // Task 11: Downcasting
        System.out.println("\nTASK 11: DOWNCASTING");
        System.out.println("--------------------");

        XXXCompetitor c = new AdvancedCompetitor(
            105, new Name("Ram", "Kewat"), "Nepal"
        );

        AdvancedCompetitor advanced =
                (AdvancedCompetitor) c;

        advanced.extraTraining();


        // Task 12: Using instanceof
        System.out.println("\nTASK 12: INSTANCEOF");
        System.out.println("-------------------");

        for (Competitor competitor : competitors) {

            if (competitor instanceof ArcheryCompetitor) {

                ArcheryCompetitor archery =
                        (ArcheryCompetitor) competitor;

                archery.displayArcheryDetails();

            } else if (competitor instanceof EsportsCompetitor) {

                EsportsCompetitor esports =
                        (EsportsCompetitor) competitor;

                esports.displayEsportsDetails();

            } else if (competitor instanceof ShootingCompetitor) {

                ShootingCompetitor shooting =
                        (ShootingCompetitor) competitor;

                shooting.displayShootingDetails();
            }
        }


        // Task 13: Safe Downcasting
        System.out.println("\nTASK 13: SAFE DOWNCASTING");
        System.out.println("-------------------------");

        Competitor esportsRef = new EsportsCompetitor(
            105, "Ram", "Valorant"
        );

        if (esportsRef instanceof EsportsCompetitor) {

            EsportsCompetitor esports =
                    (EsportsCompetitor) esportsRef;

            System.out.println("Game Played: " +
                    esports.getGamePlayed());
        }


        // Task 14: ClassCastException
        System.out.println("\nTASK 14: CLASS CAST EXCEPTION");
        System.out.println("-----------------------------");

        Competitor archeryRef = new ArcheryCompetitor(
            106, "Sita"
        );

        try {

            EsportsCompetitor wrongCast =
                    (EsportsCompetitor) archeryRef;

            wrongCast.getGamePlayed();

        } catch (ClassCastException e) {

            System.out.println(
                "Cannot cast ArcheryCompetitor to EsportsCompetitor."
            );
        }
    }
}
