package com.example.soccerteam;

import java.util.List;

public class PlayerRepository extends Repository<Player> {

    public List<Player> filterByTeam(String team) {
        return filter(p -> p.getTeam().equalsIgnoreCase(team));
    }
}
