package com.example.math;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {
    EditText math, eng,total, avg, grade;
    Button result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("총점, 평점 구하기");

        math = findViewById(R.id.math);
        eng = findViewById(R.id.eng);
        total = findViewById(R.id.total);
        avg = findViewById(R.id.avg);
        grade = findViewById(R.id.grade);
        result = findViewById(R.id.result);
        result.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int mathmatic = Integer.parseInt(math.getText().toString());
                int english = Integer.parseInt(eng.getText().toString());
                int sum = mathmatic+english;
                total.setText(""+sum);
                int avgi =(int)(sum/2);
                avg.setText(""+avgi);
                //점수에 따라 학점을 부여하시오.
                if (avgi >= 90) {
                    grade.setText("A");
                } else if (avgi >= 80) {
                    grade.setText("B");
                } else if (avgi >= 70) {
                    grade.setText("C");
                } else if (avgi>= 60) {
                    grade.setText("D");
                } else {
                    grade.setText("E");
                }
            }

        });


    }
}