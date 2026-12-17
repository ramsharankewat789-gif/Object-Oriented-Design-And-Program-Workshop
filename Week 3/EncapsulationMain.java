
package Workshop;

public class EncapsulationMain {

    public static void main(String[] args) {

        // Creating Name object
        Name name1 = new Name("Ram", "Kewat");

        // Creating XXXCompetitor object
        XXXCompetitor competitor1 = new XXXCompetitor(
            101, name1, "Beginner", "Nepal"
        );

        // Display competitor details
        System.out.println("Competitor Details");
        System.out.println("------------------");

        System.out.println("Competitor ID: " + competitor1.getCompetitorID());
        System.out.println("First Name: " + competitor1.getName().getFirstName());
        System.out.println("Last Name: " + competitor1.getName().getLastName());
        System.out.println("Level: " + competitor1.getLevel());
        System.out.println("Country: " + competitor1.getCountry());

        // Updating allowed fields
        competitor1.setCountry("India");
        competitor1.setLevel("Advanced");

        System.out.println("\nAfter Updating");
        System.out.println("------------------");

        System.out.println("Level: " + competitor1.getLevel());
        System.out.println("Country: " + competitor1.getCountry());

        // Testing validation
        System.out.println("\nTesting Validation");
        System.out.println("------------------");

        competitor1.setLevel("Expert");

        System.out.println("Competitor ID: " + competitor1.getCompetitorID());
        System.out.println("Level: " + competitor1.getLevel());

        // Testing negative competitor ID
        try {
            XXXCompetitor competitor2 = new XXXCompetitor(
                -5, name1, "Beginner", "Nepal"
            );
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
