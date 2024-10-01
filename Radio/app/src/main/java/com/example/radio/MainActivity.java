package com.example.radio;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
RadioGroup rgroup;
RadioButton male, female;
Button result;
TextView text;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        rgroup=findViewById(R.id.rgroup);
        result=findViewById(R.id.result);
        text=findViewById(R.id.text);
        result.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (rgroup.getCheckedRadioButtonId()) {
                    case R.id.male:
                        text.setText("남성이군요");
                        text.setBackgroundColor(Color.WHITE);
                        text.setTextSize(30);
                        text.setTextColor(Color.BLUE);
                        break;
                    case R.id.female:
                        text.setText("여성이군요");
                        text.setBackgroundColor(Color.YELLOW);
                        text.setTextSize(30);
                        text.setTextColor(Color.RED);
                }
            }
        });
    }
}