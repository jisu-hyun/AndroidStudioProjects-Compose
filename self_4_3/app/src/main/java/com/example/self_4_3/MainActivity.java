package com.example.self_4_3;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
EditText edt1, edi2;
Button bt1, bt2, bt3, bt4, bt5;
TextView result;
String num1, num2;
Float result1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("초간단 계산기 Self_4-3");

        edt1 = (EditText) findViewById(R.id.edt1);
        edi2 = (EditText) findViewById(R.id.edt2);

        bt1 = (Button) findViewById(R.id.bt1);
        bt2 = (Button) findViewById(R.id.bt2);
        bt3 = (Button) findViewById(R.id.bt3);
        bt4 = (Button) findViewById(R.id.bt4);
        bt5 = (Button) findViewById(R.id.bt5);

        result = findViewById(R.id.result);

        bt1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                num1 = edt1.getText().toString();
                num2 = edi2.getText().toString();
                result1=Float.parseFloat(num1) + Float.parseFloat(num2);
                result.setText("계산결과 : " + result.toString());

                if (num1.trim().equals("")||num2.trim().equals("")){
                    Toast.makeText(getApplicationContext(),
                            "입력값이 비었습니다", Toast.
                                    LENGTH_SHORT).show();
                } else {
                    result1=Float.parseFloat(num1) + Float.parseFloat(num2);
                    result.setText("계산 결과 : " + result1.toString());
                }
            }
        });

        bt2.setOnClickListener(new View.OnClickListener(){
        public void onClick(View arg0){
        num1=edt1.getText().toString();
        num2=edi2.getText().toString();
        if(num1.trim().equals("")||num2.trim().equals("")){
            Toast.makeText(getApplicationContext(),
                    "입력값이 비었습니다", Toast.
                            LENGTH_SHORT).show();
        } else {
        result1=Float.parseFloat(num1) - Float.parseFloat(num2);
        result.setText("계산 결과 : " + result.toString());
        }
        }
        });

        bt3.setOnClickListener(new View.OnClickListener(){
public void onClick(View arg0){
        num1=edt1.getText().toString();
        num2=edi2.getText().toString();
        if (num1.trim().equals("")||num2.trim().equals("")){
            Toast.makeText(getApplicationContext(),
                    "입력값이 비었습니다", Toast.
                            LENGTH_SHORT).show();
        } else {
        result1=Float.parseFloat(num1) * Float.parseFloat(num2);
        result.setText("계산 결과 : " + result.toString());
        }
        }
        });

        bt4.setOnClickListener(new View.OnClickListener(){
public void onClick(View arg0){
        num1=edi2.getText().toString();
        num2=edt1.getText().toString();
        String zero="0";
        if(num1.trim().equals("")||num2.trim().equals("")){
            Toast.makeText(getApplicationContext(),
                    "입력값이 비었습니다", Toast.
                            LENGTH_SHORT).show();
        } else if(num2.equals(zero)){
        Toast myToast = Toast.makeText(getApplicationContext(),"0으로 나눌 수 없습니다.", Toast.LENGTH_SHORT);
        myToast.show();
        } else {
        result1=Float.parseFloat(num1) / Float.parseFloat(num2);
        result.setText("계산 결과 : " + result.toString());
        }
        }
        });

        bt5.setOnClickListener(new View.OnClickListener(){
public void onClick(View arg0){
        num1=edt1.getText().toString();
        num2=edi2.getText().toString();
        if(num1.trim().equals("")||num2.trim().equals("")){
            Toast.makeText(getApplicationContext(),
                    "입력값이 비었습니다", Toast.
                            LENGTH_SHORT).show();
        } else {
        result1=Float.parseFloat(num1) % Float.parseFloat(num2);
        result.setText("계산 결과 : " + result.toString());
        }
        }
        });

    }
}