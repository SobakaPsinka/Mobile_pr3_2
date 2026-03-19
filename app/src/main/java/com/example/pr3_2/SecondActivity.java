package com.example.pr3_2;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SecondActivity extends AppCompatActivity {

    private FrameLayout fragmentContainer;
    private ActionBar actionBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        Toolbar toolbar = findViewById(R.id.toolbar_second);
        setSupportActionBar(toolbar);

        actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setTitle("Цветы");
        }

        fragmentContainer = findViewById(R.id.second_fragment_container);

        BottomNavigationView bottomNavigation = findViewById(R.id.bottom_navigation);
        bottomNavigation.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment fragment = null;
                int id = item.getItemId();

                if (id == R.id.nav_flowers) {
                    fragment = new FlowersFragment();
                    actionBar.setTitle("Цветы");
                } else if (id == R.id.nav_trees) {
                    fragment = new TreesFragment();
                    actionBar.setTitle("Деревья");
                } else if (id == R.id.nav_bushes) {
                    fragment = new BushesFragment();
                    actionBar.setTitle("Кусты");
                }

                if (fragment != null) {
                    loadFragment(fragment);
                }
                return true;
            }
        });

        if (savedInstanceState == null) {
            loadFragment(new FlowersFragment());
        }
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.second_fragment_container, fragment);
        transaction.commit();
    }
}