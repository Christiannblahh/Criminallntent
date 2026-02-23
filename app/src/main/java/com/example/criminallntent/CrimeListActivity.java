package com.example.criminallntent;

import androidx.fragment.app.Fragment;

/**
 * Activity that hosts the CrimeListFragment.
 * This is the main entry point of the application.
 */
public class CrimeListActivity extends SingleFragmentActivity {
    
    @Override
    protected Fragment createFragment() {
        return new CrimeListFragment();
    }
}

