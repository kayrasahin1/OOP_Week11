package com.example.soccerteam;

public class Team implements SoccerEntity {
    private String name;
    private String country;
    private String league;

    public Team(String name, String country, String league) {
        if (name == null || league == null) {
            throw new IllegalArgumentException("Invalid team data");
        }
        this.name = name;
        this.country = country;
        this.league = league;
    }

    public String getLeague() { return league; }
    public String getCountry() { return country; }

    @Override
    public String getId() { return name; }

    @Override
    public String getName() { return name; }
}