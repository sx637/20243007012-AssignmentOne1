package com.example.assignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Part G: the main screen.
 * Each button now shows a Toast and then starts DetailActivity,
 * passing the index of the clicked topic so the detail screen knows what to show.
 */
public class MainActivity extends AppCompatActivity {

    /** Key used to put the clicked topic index into the Intent. */
    public static final String EXTRA_INDEX = "extra_index";

    /** Short topic names, in the same order as the four buttons. */
    private String[] shortTitles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        shortTitles = getResources().getStringArray(R.array.short_titles);

        // The index matches the order of the arrays in array.xml
        bindButton(R.id.btnFacilities, 0);
        bindButton(R.id.btnEvents, 1);
        bindButton(R.id.btnClubs, 2);
        bindButton(R.id.btnSupport, 3);
    }

    /**
     * Attaches the same click behaviour to one of the ImageButtons.
     *
     * @param buttonId id of the ImageButton in activity_main.xml
     * @param index    position of this topic in the arrays
    /** Opens the detail screen for the given topic index. */

    private void bindButton(int buttonId, final int index) {
        ImageButton button = findViewById(buttonId);

        button.setOnClickListener(v -> {
            // Cheap visual confirmation that the correct button was tapped
            Toast.makeText(MainActivity.this, shortTitles[index] + " checked", Toast.LENGTH_SHORT).show();

            // Explicit Intent: start DetailActivity and hand over the index
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(EXTRA_INDEX, index);
            startActivity(intent);
        });
    }
}