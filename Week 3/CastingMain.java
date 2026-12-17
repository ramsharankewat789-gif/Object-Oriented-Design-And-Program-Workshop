
package Workshop;

import java.util.ArrayList;

public class CastingMain {

    public static void main(String[] args) {

        // Task 8: Upcasting
        System.out.println("TASK 8: UPCASTING");
        System.out.println("------------------");

        Competitor c1 = new ArcheryCompetitor(101, "Ram");

        System.out.println("Overall Score: " + c1.getOverallScore());


        // Task 9: Archery-specific method
        System.out.println("\nTASK 9: ARCHERY COMPETITOR");
        System.out.println("--------------------------");

        // c1.displayArcheryDetails();
        // This gives a compilation error because c1 is a Competitor reference.

        ArcheryCompetitor a1 = (ArcheryCompetitor) c1;
        a1.displayArcheryDetails();


        // Task 10: ArrayList and polymorphism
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

        ((AdvancedCompetitor) c).extraTraining();

    }
}
