package com.example.soccerteam;

import android.widget.EditText;
import android.text.TextWatcher;
import android.text.Editable;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TeamRepository teamRepo;
    private PlayerRepository playerRepo;

    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        TabLayout tabLayout = findViewById(R.id.tabLayout);
        EditText searchBar = findViewById(R.id.searchBar);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        DataProvider provider = new DataProvider();

        teamRepo = new TeamRepository();
        provider.createSampleTeams().forEach(teamRepo::add);

        playerRepo = new PlayerRepository();
        provider.createSamplePlayers().forEach(playerRepo::add);


        showTeams(teamRepo.getAll());


        tabLayout.addTab(tabLayout.newTab().setText("Teams"));
        tabLayout.addTab(tabLayout.newTab().setText("Players"));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {

                if (tab.getPosition() == 0) {
                    showTeams(teamRepo.getAll());
                } else {
                    showPlayers(playerRepo.getAll());
                }
            }

            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });


        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                String text = s.toString().toLowerCase();

                if (tabLayout.getSelectedTabPosition() == 0) {
                    List<Team> filtered =
                            teamRepo.filter(t -> t.getName().toLowerCase().contains(text));
                    showTeams(filtered);
                } else {
                    List<Player> filtered =
                            playerRepo.filter(p -> p.getName().toLowerCase().contains(text));
                    showPlayers(filtered);
                }
            }

            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {}
        });
    }

    private void showTeams(List<Team> teams) {
        recyclerView.setAdapter(new TeamAdapter(teams));
    }

    private void showPlayers(List<Player> players) {
        recyclerView.setAdapter(new PlayerAdapter(players));
    }
}