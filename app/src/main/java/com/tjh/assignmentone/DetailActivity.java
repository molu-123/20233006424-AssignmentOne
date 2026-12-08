package com.tjh.assignmentone;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    // Define the short title array at the top (corresponding to 0:Facilities, 1:Events, 2:Clubs, 3:Support)
    private static final String[] HEADER_TITLES = {"Facilities", "Events", "Clubs", "Support"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Receive the index value passed from MainActivity
        int topic = getIntent().getIntExtra(MainActivity.EXTRA_TOPIC, 0);

        // Obtain the data in arrays.xml
        Resources res = getResources();
        String[] titles = res.getStringArray(R.array.string_array_titles);
        String[] contents = res.getStringArray(R.array.string_array_content);
        String[] images = res.getStringArray(R.array.string_array_images);

        // Retrieve the data based on the index
        String title = titles[topic];
        String content = contents[topic];
        String imageName = images[topic].trim();
        String headerTitle = HEADER_TITLES[topic];

        // Find the View in the layout
        TextView titleView = findViewById(R.id.detailTitle);
        TextView contentView = findViewById(R.id.detailContent);
        TextView headerView = findViewById(R.id.detailHeaderTitle);
        ImageView iconView = findViewById(R.id.detailIcon);

        // Set text data
        titleView.setText(title);
        contentView.setText(content);
        headerView.setText(headerTitle);

        // Dynamically obtain the resource ID based on the image name and set the image
        int resId = res.getIdentifier(imageName, "drawable", getPackageName());
        iconView.setImageResource(resId);
    }
}