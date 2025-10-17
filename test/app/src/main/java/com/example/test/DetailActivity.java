package com.example.test;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {

    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvResult = findViewById(R.id.tvResult);

        // Nhận dữ liệu
        String name = getIntent().getStringExtra("name");
        String age = getIntent().getStringExtra("age");
        String gender = getIntent().getStringExtra("gender");

        // Xử lý hiển thị lời chào
        String message;
        if (gender.equalsIgnoreCase("Nam")) {
            message = "Xin chào anh " + name + " (" + age + " tuổi)";
        } else {
            message = "Xin chào chị " + name + " (" + age + " tuổi)";
        }

        tvResult.setText(message);
    }
}
