package com.example.criminallntent;

import android.content.Context;
import android.content.Intent;

import androidx.fragment.app.Fragment;

import java.util.UUID;

/**
 * Activity that hosts the CrimeFragment for viewing/editing crime details.
 */
public class CrimeActivity extends SingleFragmentActivity {
    
    private static final String EXTRA_CRIME_ID = "com.example.criminallntent.crime_id";
    
    /**
     * Create an intent to start CrimeActivity with a specific crime ID.
     * @param packageContext Context
     * @param crimeId UUID of the crime to display
     * @return Intent to start CrimeActivity
     */
    public static Intent newIntent(Context packageContext, UUID crimeId) {
        Intent intent = new Intent(packageContext, CrimeActivity.class);
        intent.putExtra(EXTRA_CRIME_ID, crimeId);
        return intent;
    }
    
    @Override
    protected Fragment createFragment() {
        UUID crimeId = (UUID) getIntent().getSerializableExtra(EXTRA_CRIME_ID);
        if (crimeId != null) {
            return CrimeFragment.newInstance(crimeId);
        }
        // Return empty fragment if no ID provided (shouldn't happen normally)
        return new CrimeFragment();
    }
}
