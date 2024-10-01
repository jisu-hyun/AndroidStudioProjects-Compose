package com.example.a0601_3;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class s extends AppCompatActivity {
TextView tvname, tvage,tvyear;
Button back;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_s);
        tvname = findViewById(R.id.tvname);
        tvage = findViewById(R.id.tvage);
        back = findViewById(R.id.btnBack);
        tvyear = findViewById(R.id.tvyear);
        int year = getIntent().getIntExtra("msg2",0);


        int birth = 2023-year+1;
        tvyear.setText("태어난 년도 "+birth);

        Intent intent = getIntent();
        intent.getStringExtra("mag1");
        tvname.setText(intent.getStringExtra("msg1"));
        tvage.setText(""+intent.getIntExtra("msg2",0));;
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
    }
}