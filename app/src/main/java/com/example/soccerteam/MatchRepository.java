package com.example.soccerteam;

import java.util.ArrayList;
import java.util.List;

public class MatchRepository {

    private List<Match> matches = new ArrayList<>();

    public void add(Match match) {
        if (match == null) throw new IllegalArgumentException();
        matches.add(match);
    }

    public List<Match> getAll() {
        return new ArrayList<>(matches);
    }

    public List<Match> filterByTeam(String team) {
        List<Match> result = new ArrayList<>();
        for (Match m : matches) {
            if (m.getHomeTeam().equalsIgnoreCase(team) ||
                    m.getAwayTeam().equalsIgnoreCase(team)) {
                result.add(m);
            }
        }
        return result;
    }
}
