package com.example.table;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
Button[] numButtons = new Button[10]; //자바에서 쓸 함수
Integer[] numBtnIds={R.id.b0,R.id.b1,R.id.b2,R.id.b3,R.id.b4,R.id.b5,R.id.b6,R.id.b7,R.id.b8,R.id.b9};
EditText num1, num2;
TextView result;
Button add, mul, sub, div;
int inum1, inum2;
String snum1, snum2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("tableLayout 계산기 구현하기");

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id. num2);

        add =  findViewById(R.id.add);
        sub = findViewById(R.id.sub);
        mul = findViewById(R.id.mul);
        div = findViewById(R.id.div);
        result = findViewById(R.id.result);

        for(int i=0; i<numBtnIds.length; i++){
        //이갯수를 알아 그럼 10을 쓰면 되는데 모루면 속성값을 이용해라
            numButtons[i]=findViewById(numBtnIds[i]);
            //버튼마다 for문을 돌려서 숫자 키패드를 눌렀을때 반영이 되어야함
            for(int i=0; i<numBtnIds.length; i++){
            final int index= i;


                numButtons[index].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if(num1.isFocused() == true){
                            snum1=num1.getText().toString() +
                                    numButtons[index].getText().toString();
                            num1.setText(snum1);

                        }else if(num2.isFocused() == true){
                            snum2=num2.getText().toString()+
                                    numButtons[index].getText().toString();
                            num2.setText(snum2);
                        }else {
                            Toast.makeText(getApplicationContext(),"숫자부터 입력 바랍니다", Toast.LENGTH_LONG).show();
                        }
                    }
                });


            }
            add.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int res = Integer.parseInt(num1.getText().toString())+
                            Integer.parseInt(num2.getText().toString());
                    result.setText("계산결과: "+res);
                }
            });
        }

    }
}