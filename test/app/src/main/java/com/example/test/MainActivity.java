package com.example.test;


import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;

public class MainActivity extends AppCompatActivity {

    EditText edtName, edtAge;
    RadioGroup rgGender;
    Button btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        edtAge = findViewById(R.id.edtAge);
        rgGender = findViewById(R.id.rgGender);
        btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = edtName.getText().toString().trim();
                String age = edtAge.getText().toString().trim();

                int selectedId = rgGender.getCheckedRadioButtonId();
                if (selectedId == -1) {
                    edtName.setError("Vui lòng chọn giới tính");
                    return;
                }
                RadioButton rb = findViewById(selectedId);
                String gender = rb.getText().toString();

                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("age", age);
                intent.putExtra("gender", gender);
                startActivity(intent);
            }
        });
    }
}
