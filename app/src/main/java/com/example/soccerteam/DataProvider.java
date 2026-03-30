package com.example.soccerteam;

import java.util.*;

public class DataProvider {

    public List<Team> createSampleTeams() {
        return Arrays.asList(
                new Team("Barcelona", "Spain", "La Liga"),
                new Team("Manchester City", "England", "Premier League"),
                new Team("Bayern Munich", "Germany", "Bundesliga")
        );
    }

    public List<Player> createSamplePlayers() {
        return Arrays.asList(
                new Player("Erling Haaland", "Forward", "Manchester City"),
                new Player("Lamine Yamal", "Forward", "Barcelona"),
                new Player("Joshua Kimmich", "Midfielder", "Bayern Munich")
        );
    }

    public List<Match> createSampleMatches() {
        return Arrays.asList(
                new Match("Barcelona", "Real Madrid", "2-1"),
                new Match("Bayern Munich", "Dortmund", "3-0")
        );
    }
}
