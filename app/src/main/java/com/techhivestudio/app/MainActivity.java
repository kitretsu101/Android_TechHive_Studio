package com.techhivestudio.app;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.techhivestudio.app.ui.engineers.EngineersFragment;
import com.techhivestudio.app.ui.home.HomeFragment;
import com.techhivestudio.app.ui.portfolio.PortfolioFragment;

/**
 * Main activity hosting the bottom navigation and fragment container.
 */
public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupNavigation();

        // Load home fragment by default
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }
    }

    private void setupNavigation() {
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment fragment = null;
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_home) {
                fragment = new HomeFragment();
            } else if (itemId == R.id.navigation_engineers) {
                fragment = new EngineersFragment();
            } else if (itemId == R.id.navigation_portfolio) {
                fragment = new PortfolioFragment();
            }

            if (fragment != null) {
                loadFragment(fragment);
            }
            return true;
        });
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out);
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }

    /**
     * Navigate to Engineers screen programmatically.
     * Called when user clicks "Our Engineers" from anywhere in the app.
     */
    public void navigateToEngineers() {
        bottomNavigationView.setSelectedItemId(R.id.navigation_engineers);
    }

    /**
     * Navigate to Portfolio screen programmatically.
     * Called when user clicks "View Portfolio" button.
     */
    public void navigateToPortfolio() {
        bottomNavigationView.setSelectedItemId(R.id.navigation_portfolio);
    }
}
