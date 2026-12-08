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

    // 定义顶部的短标题数组（对应 0:Facilities, 1:Events, 2:Clubs, 3:Support）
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

        // 1. 接收从 MainActivity 传来的索引值
        int topic = getIntent().getIntExtra(MainActivity.EXTRA_TOPIC, 0);

        // 2. 获取 arrays.xml 中的数据
        Resources res = getResources();
        String[] titles = res.getStringArray(R.array.string_array_titles);
        String[] contents = res.getStringArray(R.array.string_array_content);
        String[] images = res.getStringArray(R.array.string_array_images);

        // 3. 根据索引取出数据
        String title = titles[topic];
        String content = contents[topic];
        String imageName = images[topic].trim();
        String headerTitle = HEADER_TITLES[topic];

        // 4. 找到布局中的 View
        TextView titleView = findViewById(R.id.detailTitle);
        TextView contentView = findViewById(R.id.detailContent);
        TextView headerView = findViewById(R.id.detailHeaderTitle);
        ImageView iconView = findViewById(R.id.detailIcon);

        // 5. 设置文字数据
        titleView.setText(title);
        contentView.setText(content);
        headerView.setText(headerTitle);

        // 6. 动态根据图片名称获取资源 ID 并设置图片
        int resId = res.getIdentifier(imageName, "drawable", getPackageName());
        iconView.setImageResource(resId);
    }
}