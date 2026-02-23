package com.example.criminallntent;

import android.os.Bundle;

import androidx.annotation.LayoutRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/**
 * Abstract base activity for hosting a single fragment.
 * Subclasses must implement createFragment() to provide the fragment to display.
 */
public abstract class SingleFragmentActivity extends AppCompatActivity {
    
    /**
     * Create the fragment to be hosted by this activity.
     * @return Fragment instance
     */
    protected abstract Fragment createFragment();
    
    /**
     * Get the layout resource ID for this activity.
     * Override to use a custom layout.
     * @return Layout resource ID
     */
    @LayoutRes
    protected int getLayoutResId() {
        return R.layout.activity_fragment;
    }
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResId());
        
        FragmentManager fm = getSupportFragmentManager();
        Fragment fragment = fm.findFragmentById(R.id.fragment_container);
        
        if (fragment == null) {
            fragment = createFragment();
            fm.beginTransaction()
                    .add(R.id.fragment_container, fragment)
                    .commit();
        }
    }
}

