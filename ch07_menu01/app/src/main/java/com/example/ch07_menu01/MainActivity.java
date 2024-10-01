package com.example.ch07_menu01;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends AppCompatActivity {
LinearLayout linear; // 멤버 변수
    Button bt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        linear = findViewById(R.id.linear);
        bt = findViewById(R.id.bt);

    }// 메소드1
    //메소드2
    public Boolean OnCreateOptionMenu(Menu menu){
        super.onCreateOptionsMenu(menu); //메뉴 등록하는 메소드
        // 주 기억장치에 메누파일 인플레이트 해서 올린다
        MenuInflater minflator = getMenuInflater(); //전역함수
        minflator.inflate(R.menu.menu1,menu);
        return true;
    }

    public boolean onOptionsItemsSelected(@NonNull MenuItem item) {
        super.onOptionsItemSelected(item);
        switch (item.getItemId()) {
            case R.id.red:
                linear.setBackgroundColor(Color.RED);
                break;
            case R.id.blue:
                linear.setBackgroundColor(Color.BLUE);
                break;
            case R.id.green:
                linear.setBackgroundColor(Color.GREEN);
                break;
            case R.id.rotate:
                bt.setRotation(30);
                break;
            case R.id.size:
                bt.setScaleX(2);
                return true;
        }
        return false;
    }

}//class