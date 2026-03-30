package com.example.soccerteam;

public class Player implements SoccerEntity {
    private String name;
    private String position;
    private String team;

    public Player(String name, String position, String team) {
        if (name == null || team == null) {
            throw new IllegalArgumentException("Invalid player data");
        }
        this.name = name;
        this.position = position;
        this.team = team;
    }

    public String getTeam() { return team; }
    public String getPosition() { return position; }

    @Override
    public String getId() { return name; }

    @Override
    public String getName() { return name; }
}
