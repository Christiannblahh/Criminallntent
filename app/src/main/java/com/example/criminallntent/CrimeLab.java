package com.example.criminallntent;

import android.content.Context;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * CrimeLab singleton class.
 * Holds the list of crimes and provides access to crime data.
 * Simulates a database for crime storage.
 */
public class CrimeLab {
    
    private static CrimeLab sCrimeLab;
    
    private List<Crime> mCrimes;
    
    /**
     * Get the singleton instance of CrimeLab.
     * @param context Application context
     * @return CrimeLab instance
     */
    public static CrimeLab get(Context context) {
        if (sCrimeLab == null) {
            sCrimeLab = new CrimeLab(context);
        }
        return sCrimeLab;
    }
    
    private CrimeLab(Context context) {
        mCrimes = new ArrayList<>();
        
        // Generate dummy crimes for demonstration
        for (int i = 0; i < 100; i++) {
            Crime crime = new Crime();
            crime.setTitle("Crime #" + (i + 1));
            crime.setSolved(i % 2 == 0); // Every other crime is solved
            mCrimes.add(crime);
        }
    }
    
    /**
     * Get the list of all crimes.
     * @return List of crimes
     */
    public List<Crime> getCrimes() {
        return mCrimes;
    }
    
    /**
     * Get a specific crime by its UUID.
     * @param id UUID of the crime
     * @return Crime object or null if not found
     */
    public Crime getCrime(UUID id) {
        for (Crime crime : mCrimes) {
            if (crime.getId().equals(id)) {
                return crime;
            }
        }
        return null;
    }
}

