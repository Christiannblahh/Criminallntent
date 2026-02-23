package com.example.criminallntent;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.UUID;

/**
 * CrimeFragment displays and allows editing of crime details.
 */
public class CrimeFragment extends Fragment {
    
    private static final String ARG_CRIME_ID = "crime_id";
    
    private Crime mCrime;
    private EditText mTitleField;
    private Button mDateButton;
    private CheckBox mSolvedCheckBox;
    
    private SimpleDateFormat mDateFormat;
    
    /**
     * Create a new instance of CrimeFragment with crime ID argument.
     * @param crimeId UUID of the crime to display
     * @return New CrimeFragment instance
     */
    public static CrimeFragment newInstance(UUID crimeId) {
        Bundle args = new Bundle();
        args.putSerializable(ARG_CRIME_ID, crimeId);
        
        CrimeFragment fragment = new CrimeFragment();
        fragment.setArguments(args);
        return fragment;
    }
    
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        mDateFormat = new SimpleDateFormat("EEEE, MMM dd, yyyy", Locale.getDefault());
        
        Bundle args = getArguments();
        if (args != null) {
            UUID crimeId = (UUID) args.getSerializable(ARG_CRIME_ID);
            if (crimeId != null && getActivity() != null) {
                mCrime = CrimeLab.get(getActivity()).getCrime(crimeId);
            }
        }
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, 
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_crime, container, false);
        
        mTitleField = view.findViewById(R.id.crime_title);
        mDateButton = view.findViewById(R.id.crime_date);
        mSolvedCheckBox = view.findViewById(R.id.crime_solved);
        
        // Only populate if crime exists
        if (mCrime != null) {
            mTitleField.setText(mCrime.getTitle());
            mDateButton.setText(mDateFormat.format(mCrime.getDate()));
            mSolvedCheckBox.setChecked(mCrime.isSolved());
        }
        
        mTitleField.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Not used
            }
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (mCrime != null) {
                    mCrime.setTitle(s.toString());
                }
            }
            
            @Override
            public void afterTextChanged(Editable s) {
                // Not used
            }
        });
        
        mDateButton.setEnabled(false); // Date picking not implemented
        
        mSolvedCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (mCrime != null) {
                mCrime.setSolved(isChecked);
            }
        });
        
        return view;
    }
}
