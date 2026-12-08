package com.tjh.assignmentone;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        // 获取从 MainActivity 传过来的 topic 索引
        int topic = getIntent().getIntExtra(MainActivity.EXTRA_TOPIC, 0);

        // 用 Toast 验证是否接收成功（对应 Part G 的验证）
        Toast.makeText(this, "Received Topic ID: " + topic, Toast.LENGTH_SHORT).show();

    }
}