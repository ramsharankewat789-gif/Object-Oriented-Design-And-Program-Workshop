
package Workshop;

public class EsportsCompetitor extends Competitor {

    private String gamePlayed;

    public EsportsCompetitor(int competitorID, String name, String gamePlayed) {
        super(competitorID, name);
        this.gamePlayed = gamePlayed;
    }

    @Override
    public double getOverallScore() {
        return 90.0;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }

    public void displayEsportsDetails() {
        System.out.println("Game Played: " + gamePlayed);
    }
}
