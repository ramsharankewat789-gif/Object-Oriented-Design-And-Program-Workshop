
package Workshop;

public class XXXCompetitor {

    // Private fields
    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    // Constructor
    public XXXCompetitor(int competitorID, Name name, String level, String country) {

        // Validating competitor ID
        if (competitorID >= 0) {
            this.competitorID = competitorID;
        } else {
            System.out.println("Competitor ID cannot be negative.");
            this.competitorID = 0;
        }

        this.name = name;
        setLevel(level);
        this.country = country;
    }

    // Getter for competitorID
    public int getCompetitorID() {
        return competitorID;
    }

    // Getter and Setter for name
    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    // Getter and Setter for level
    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {

        if (level != null &&
            (level.equals("Beginner") ||
             level.equals("Intermediate") ||
             level.equals("Advanced"))) {

            this.level = level;

        } else {
            System.out.println("Invalid competitor level.");
        }
    }

    // Getter and Setter for country
    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Method Overriding
    public double getOverallScore() {
        return 0.0;
    }

    // Method Overloading: Average of three scores
    public double getOverallScore(double score1, double score2, double score3) {

        double average = (score1 + score2 + score3) / 3;

        return average;
    }

    // Method Overloading: Weighted average
    public double getOverallScore(double score1, double score2, double score3,
                                  double weight1, double weight2, double weight3) {

        double totalWeight = weight1 + weight2 + weight3;

        if (totalWeight > 0) {

            double weightedAverage =
                    (score1 * weight1 + score2 * weight2 + score3 * weight3)
                    / totalWeight;

            return weightedAverage;

        } else {
            System.out.println("Total weight must be greater than zero.");
            return 0.0;
        }
    }
}
