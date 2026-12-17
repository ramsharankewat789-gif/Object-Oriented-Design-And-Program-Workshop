
package Workshop;

public class PolymorphismMain {

    public static void main(String[] args) {

        // Creating Name objects
        Name name1 = new Name("Ram", "Kewat");
        Name name2 = new Name("Sita", "Sharma");
        Name name3 = new Name("Hari", "Thapa");

        // Creating objects of different subclasses
        BeginnerCompetitor beginner = new BeginnerCompetitor(
            101, name1, "Nepal"
        );

        IntermediateCompetitor intermediate = new IntermediateCompetitor(
            102, name2, "India"
        );

        AdvancedCompetitor advanced = new AdvancedCompetitor(
            103, name3, "Nepal"
        );

        // Task 4: Method Overriding
        System.out.println("METHOD OVERRIDING");
        System.out.println("------------------");

        System.out.println("Beginner Score: " + beginner.getOverallScore());
        System.out.println("Intermediate Score: " + intermediate.getOverallScore());
        System.out.println("Advanced Score: " + advanced.getOverallScore());

        // Task 5: Runtime Polymorphism
        System.out.println("\nRUNTIME POLYMORPHISM");
        System.out.println("------------------");

        XXXCompetitor c = new AdvancedCompetitor(
            104, name1, "Nepal"
        );

        System.out.println("Overall Score: " + c.getOverallScore());

        // Task 5: Method Overloading
        System.out.println("\nMETHOD OVERLOADING");
        System.out.println("------------------");

        // Average of three scores
        double average = c.getOverallScore(80, 70, 90);

        System.out.println("Average Score: " + average);

        // Selecting weights based on competitor level
        double weight1 = 0;
        double weight2 = 0;
        double weight3 = 0;

        if (c.getLevel().equals("Beginner")) {

            weight1 = 0.5;
            weight2 = 0.3;
            weight3 = 0.2;

        } else if (c.getLevel().equals("Intermediate")) {

            weight1 = 0.4;
            weight2 = 0.35;
            weight3 = 0.25;

        } else if (c.getLevel().equals("Advanced")) {

            weight1 = 0.3;
            weight2 = 0.3;
            weight3 = 0.4;
        }

        // Weighted average
        double weightedAverage = c.getOverallScore(
            80, 70, 90, weight1, weight2, weight3
        );

        System.out.println("Weighted Average: " + weightedAverage);
    }
}
