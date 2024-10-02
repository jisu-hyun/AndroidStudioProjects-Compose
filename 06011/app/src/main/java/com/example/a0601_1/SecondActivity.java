package com.example.a0601_1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {
Button btnSecond,btngo;
RadioGroup group;
RadioButton rdo, rdothird;
TextView textView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textView = findViewById(R.id.textview);
        btnSecond = findViewById(R.id.btnSecond);

        btngo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (group.getCheckedRadioButtonId()){
                    case R.id.rdo:
                        Intent intent2 = new Intent(getApplicationContext(),
                                SecondActivity.class);
                        startActivity(intent2);
                        break;
                    case R.id.rdothird:
                        Intent intent3 = new Intent(getApplicationContext(),
                                Third.class);
                }
            }
        });



    }
}