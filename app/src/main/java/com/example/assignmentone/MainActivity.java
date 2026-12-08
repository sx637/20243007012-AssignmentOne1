package com.example.assignmentone;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Part E: the main screen.
 * Every ImageButton gets a click listener that only shows a Toast for now,
 * so we can confirm the buttons are wired up before adding navigation.
 */
public class MainActivity extends AppCompatActivity {

    /** Short topic names, in the same order as the four buttons. */
    private String[] shortTitles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        shortTitles = getResources().getStringArray(R.array.short_titles);

        ImageButton btnFacilities = findViewById(R.id.btnFacilities);
        ImageButton btnEvents = findViewById(R.id.btnEvents);
        ImageButton btnClubs = findViewById(R.id.btnClubs);
        ImageButton btnSupport = findViewById(R.id.btnSupport);

        btnFacilities.setOnClickListener(v -> showToast(0));
        btnEvents.setOnClickListener(v -> showToast(1));
        btnClubs.setOnClickListener(v -> showToast(2));
        btnSupport.setOnClickListener(v -> showToast(3));
    }

    /**
     * Shows a short confirmation message for the clicked topic.
     *
     * @param index position of the topic in the arrays
     */
    private void showToast(int index) {
        Toast.makeText(this, shortTitles[index] + " clicked", Toast.LENGTH_SHORT).show();
    }
}