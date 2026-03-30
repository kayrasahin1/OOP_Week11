package com.example.soccerteam;

public class Demo {

    public static void main(String[] args) {

        DataProvider provider = new DataProvider();

        TeamRepository teamRepo = new TeamRepository();
        provider.createSampleTeams().forEach(teamRepo::add);

        PlayerRepository playerRepo = new PlayerRepository();
        provider.createSamplePlayers().forEach(playerRepo::add);

        var barcaPlayers =
                playerRepo.filter(p -> p.getTeam().equals("Barcelona"));

        var sortedTeams = teamRepo.sortByName();

        TeamIterator iterator = new TeamIterator(teamRepo.getAll());

        while (iterator.hasNext()) {
            System.out.println(iterator.next().getName());
        }
    }
}
