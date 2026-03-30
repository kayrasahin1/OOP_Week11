package com.example.soccerteam;

public class Match {
    private String homeTeam;
    private String awayTeam;
    private String score;

    public Match(String homeTeam, String awayTeam, String score) {
        if (homeTeam == null || awayTeam == null) {
            throw new IllegalArgumentException("Invalid match data");
        }
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = score;
    }

    public String getHomeTeam() { return homeTeam; }
    public String getAwayTeam() { return awayTeam; }
    public String getScore() { return score; }
}
