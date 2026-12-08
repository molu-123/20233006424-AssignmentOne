package com.tjh.assignmentone;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. 找到四个按钮的视图
        View btnFacilities = findViewById(R.id.btnFacilities);
        View btnEvents = findViewById(R.id.btnEvents);
        View btnClubs = findViewById(R.id.btnClubs);
        View btnSupport = findViewById(R.id.btnSupport);

        // 2. 为四个按钮添加点击事件和 Toast 提示
        btnFacilities.setOnClickListener(v ->
                Toast.makeText(this, "Facilities clicked", Toast.LENGTH_SHORT).show());

        btnEvents.setOnClickListener(v ->
                Toast.makeText(this, "Events clicked", Toast.LENGTH_SHORT).show());

        btnClubs.setOnClickListener(v ->
                Toast.makeText(this, "Clubs clicked", Toast.LENGTH_SHORT).show());

        btnSupport.setOnClickListener(v ->
                Toast.makeText(this, "Support clicked", Toast.LENGTH_SHORT).show());
    }
}