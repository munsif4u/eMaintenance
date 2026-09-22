package com.example.emaintenance;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.emaintenance.ui.home.HomeFragment;
import com.example.emaintenance.ui.operations.OperationFragment;
import com.example.emaintenance.ui.planwo.PlanFragment;
import com.example.emaintenance.ui.stats.StatsFragment;
import com.example.emaintenance.ui.tickets.TicketFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;
    HomeFragment homeFragment = new HomeFragment();
    StatsFragment statsFragment = new StatsFragment();
    TicketFragment ticketFragment = new TicketFragment();
    PlanFragment planFragment = new PlanFragment();
    OperationFragment operationFragment = new OperationFragment();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        getSupportFragmentManager().beginTransaction().replace(R.id.container, homeFragment).commit();

        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.home) {
                    getSupportFragmentManager().beginTransaction().replace(R.id.container, homeFragment).commit();
                    return true;
                } else if (itemId == R.id.stats) {
                    getSupportFragmentManager().beginTransaction().replace(R.id.container, statsFragment).commit();
                    return true;
                } else if (itemId == R.id.ticket) {
                    getSupportFragmentManager().beginTransaction().replace(R.id.container, ticketFragment).commit();
                    return true;
                } else if (itemId == R.id.plan) {
                    getSupportFragmentManager().beginTransaction().replace(R.id.container, planFragment).commit();
                    return true;
                } else if (itemId == R.id.operations) {
                    getSupportFragmentManager().beginTransaction().replace(R.id.container, operationFragment).commit();
                    return true;
                }
                return false;
            }
        });
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }



    }




}