package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
Button btn1, btn2;
RadioButton male, female;
TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        male=findViewById(R.id.male);
        female=findViewById(R.id.female);
        result=findViewById(R.id.result);

        male.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                result.setText("남성을 선택하였습니다");
                result.setBackgroundColor(Color.WHITE);
                result.setTextSize(30);
            }
        });
        female.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                result.setText("여성을 선택하였습니다");
                result.setBackgroundColor(Color.WHITE);
                result.setTextSize(30);
            }
        });

        btn1= findViewById(R.id.btn1);
        btn2=findViewById(R.id.btn2);

        //이벤트 리스너
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btn1.setText("버튼 누르셨나요?           무엇을 도와드릴까요?");
            }
        });
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btn2.setBackgroundColor(Color.GREEN);
            }
        });
    }
}
class Student {
    private int no;
    private String name;
    public void setNo(int no){
        this.no =no;
    }
    public void setName(String name){
        this.name=name;
    }
}