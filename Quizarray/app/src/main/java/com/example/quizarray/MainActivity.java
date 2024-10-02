package com.example.quizarray;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
Button q1, q2, q3;
Integer qid[]={R.id.q1,R.id.q2,R.id.q3}; //초기화
Button q[] ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        q = new Button[3];
        for(int i=0; i<3; i++){
            q[i] =findViewById(qid[i]);
        }
        for (int i =0; i<3; i++){
            q[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    //문제다른 내용을 다르게 프로그래밍하면 된다.
                }
            });
        }
    }
}