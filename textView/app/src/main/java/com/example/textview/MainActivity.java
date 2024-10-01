package com.example.textview;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
TextView content, result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        content = findViewById(R.id.content);
        result = findViewById(R.id.result);

        content.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                result.setText(content.getText().toString()+"이쁜 학생들");
            }
        });
    }
}