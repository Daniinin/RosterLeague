package org.rosterleague.common;

public class TeamStanding {
    private String teamName;
    private int matchesPlayed;
    private int points;

    // Constructor
    public TeamStanding(String teamName, int matchesPlayed, int points) {
        this.teamName = teamName;
        this.matchesPlayed = matchesPlayed;
        this.points = points;
    }

    // GETTERS (Sunt esențiali pentru ca JSF să vadă datele)
    public String getTeamName() { return teamName; }
    public int getMatchesPlayed() { return matchesPlayed; }
    public int getPoints() { return points; }

    // SETTERS (Îi folosim în MatchesBean pentru calcul)
    public void setMatchesPlayed(int matchesPlayed) { this.matchesPlayed = matchesPlayed; }
    public void setPoints(int points) { this.points = points; }
}