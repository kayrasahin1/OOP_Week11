package com.example.soccerteam;

import java.util.List;

public class TeamRepository extends Repository<Team> {

    public List<Team> filterByLeague(String league) {
        return filter(t -> t.getLeague().equalsIgnoreCase(league));
    }
}
