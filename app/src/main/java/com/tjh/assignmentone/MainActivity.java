package com.tjh.assignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Define the Key for transmitting data
    public static final String EXTRA_TOPIC = "extra_topic";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Full-screen status bar adaptation
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Bind the view of the four buttons
        View btnFacilities = findViewById(R.id.btnFacilities);
        View btnEvents = findViewById(R.id.btnEvents);
        View btnClubs = findViewById(R.id.btnClubs);
        View btnSupport = findViewById(R.id.btnSupport);

        // Facilities (index 0)
        btnFacilities.setOnClickListener(v -> {
            Toast.makeText(this, "Facilities clicked", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(EXTRA_TOPIC, 0);
            startActivity(intent);
        });

        // Events (index 1)
        btnEvents.setOnClickListener(v -> {
            Toast.makeText(this, "Events clicked", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(EXTRA_TOPIC, 1);
            startActivity(intent);
        });

        // Clubs (index 2)
        btnClubs.setOnClickListener(v -> {
            Toast.makeText(this, "Clubs clicked", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(EXTRA_TOPIC, 2);
            startActivity(intent);
        });

        // Support (index 3)
        btnSupport.setOnClickListener(v -> {
            Toast.makeText(this, "Support clicked", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(EXTRA_TOPIC, 3);
            startActivity(intent);
        });
    }
}