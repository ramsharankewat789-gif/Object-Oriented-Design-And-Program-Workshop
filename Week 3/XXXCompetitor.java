package Workshop;


public class XXXCompetitor {

    // Private fields
    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    // Constructor
    public XXXCompetitor(int competitorID, Name name, String level, String country) {

        if (competitorID >= 0) {
            this.competitorID = competitorID;
        } else {
            throw new IllegalArgumentException("Competitor ID cannot be negative.");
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

        if (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced")) {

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

    // getOverallScore method
    public double getOverallScore() {
        return 0.0;
    }

    // Method Overloading: Average of scores
    public double getOverallScore(double score1, double score2, double score3) {

        return (score1 + score2 + score3) / 3;
    }

    // Method Overloading: Weighted average
    public double getOverallScore(double score1, double score2, double score3,
                                  double weight1, double weight2, double weight3) {

        return (score1 * weight1 + score2 * weight2 + score3 * weight3)
                / (weight1 + weight2 + weight3);
    }
}
