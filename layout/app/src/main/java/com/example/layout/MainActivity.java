package com.example.layout;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
EditText seat, result;
Button btnchoice;
Button b1,b2,b3,b4,b5,b6,b7;
Button [] seats = new Button[7]; //자바에서 쓸 배열
Integer[] seatsId  = {R.id.b1,R.id.b2,R.id.b3,R.id.b4,R.id.b5,R.id.b6,R.id.b7};
Boolean[] list = new Boolean[7];


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("영화 예약 어플리케이션 ");

        seat = findViewById(R.id.seat);
        result =findViewById(R.id.result);
        btnchoice=findViewById(R.id.btnchoice);
        b1=findViewById(R.id.b1);

        for(int i=0; i<7; i++) {
            seats[i] = findViewById(seatsId[i]);
            list[i] =false;

            btnchoice.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int input =Integer.parseInt(seat.getText().toString());

                    if (list[input-1] == false) {
                        seats[input - 1].setTextColor(Color.RED);
                        seats[input - 1].setBackgroundColor(Color.YELLOW);
                        seats[input - 1].setTextSize(40);
                        result.setText("예약좌석  " + input + "번 좌석입니다");
                        seat.setText("");
                        list[input-1] = true;

                    }
                else  {
                    result.setText("선택하신 좌석은 이미 예약좌석입니다");
                }

                } //onclick
            });//event
        }









    }// oncreate
}// class