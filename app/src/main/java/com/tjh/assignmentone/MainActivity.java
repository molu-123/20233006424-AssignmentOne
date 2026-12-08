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

    // 定义传递数据的 Key
    public static final String EXTRA_TOPIC = "extra_topic";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // 全面屏状态栏适配
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 绑定四个按钮的视图
        View btnFacilities = findViewById(R.id.btnFacilities);
        View btnEvents = findViewById(R.id.btnEvents);
        View btnClubs = findViewById(R.id.btnClubs);
        View btnSupport = findViewById(R.id.btnSupport);

        // 1. Facilities (索引 0)
        btnFacilities.setOnClickListener(v -> {
            Toast.makeText(this, "Facilities clicked", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(EXTRA_TOPIC, 0);
            startActivity(intent);
        });

        // 2. Events (索引 1)
        btnEvents.setOnClickListener(v -> {
            Toast.makeText(this, "Events clicked", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(EXTRA_TOPIC, 1);
            startActivity(intent);
        });

        // 3. Clubs (索引 2)
        btnClubs.setOnClickListener(v -> {
            Toast.makeText(this, "Clubs clicked", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(EXTRA_TOPIC, 2);
            startActivity(intent);
        });

        // 4. Support (索引 3)
        btnSupport.setOnClickListener(v -> {
            Toast.makeText(this, "Support clicked", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(EXTRA_TOPIC, 3);
            startActivity(intent);
        });
    }
}