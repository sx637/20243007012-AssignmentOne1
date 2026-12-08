package com.example.assignmentone;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Part H: the detail screen.
 * It reads the topic index that MainActivity passed in, then picks the matching
 * title, content and image from arrays.xml. No if statements and no switch cases:
 * the index is used directly as the position in each array.
 */
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 1. Get the index of the button that was clicked
        int index = getIntent().getIntExtra(MainActivity.EXTRA_INDEX, 0);

        // 2. Read the three arrays that live in res/values/array.xml
        String[] titles = getResources().getStringArray(R.array.string_array_titles);
        String[] contents = getResources().getStringArray(R.array.string_array_content);
        String[] images = getResources().getStringArray(R.array.string_array_images);
        String[] shortTitles = getResources().getStringArray(R.array.short_titles);

        // 3. Find the views in activity_detail.xml
        TextView headerTitle = findViewById(R.id.txtDetailHeader);
        ImageView headerIcon = findViewById(R.id.imgDetailIcon);
        TextView titleView = findViewById(R.id.txtDetailTitle);
        TextView contentView = findViewById(R.id.txtDetailContent);

        // 4. Fill them with the data for this index
        headerTitle.setText(shortTitles[index]);
        titleView.setText(titles[index].trim());
        contentView.setText(contents[index].trim());

        // The image names in array.xml are strings, so turn the string into a drawable id.
        // trim() is needed because the names in array.xml are surrounded by spaces.
        String imageName = images[index].trim();
        int imageId = getResources().getIdentifier(imageName, "drawable", getPackageName());
        headerIcon.setImageResource(imageId);
    }
}