package com.promasterbro554.quickcalcy;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnNavigationItemSelectedListener(this);

        // Load the default fragment
        if (savedInstanceState == null) {
            loadFragment(new DiscountFragment());
        }
    }

    private boolean loadFragment(Fragment fragment) {
        if (fragment != null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
            return true;
        }
        return false;
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Fragment fragment = null;
        int itemId = item.getItemId();
        if (itemId == R.id.nav_discount) {
            fragment = new DiscountFragment();
        } else if (itemId == R.id.nav_tips) {
            fragment = new TipsFragment();
        } else if (itemId == R.id.nav_units) {
            fragment = new UnitsFragment();
        } else if (itemId == R.id.nav_average) {
            fragment = new AverageFragment();
        } else if (itemId == R.id.nav_powers) {
            fragment = new PowersFragment();
        } else if (itemId == R.id.nav_ratios) {
            fragment = new RatiosFragment();
        }
        return loadFragment(fragment);
    }
}