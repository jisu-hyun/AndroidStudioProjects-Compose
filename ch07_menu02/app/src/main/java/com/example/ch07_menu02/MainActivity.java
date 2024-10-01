package com.example.ch07_menu02;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends AppCompatActivity {
LinearLayout linear;
Button bt;
    @Override
    protected void onCreate(Bundle savedInstanceState) { //메소드1
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        linear = findViewById(R.id.linear);
        bt =findViewById(R.id.bt);
    }//menu method2

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        menu.add(0,1,0,"빨강");
        menu.add(0,2,0,"초록");
        menu.add(0,3,0,"파랑");;

        SubMenu subMenu = menu.addSubMenu("기타 >> ");
        subMenu.add(0,4,0,"버튼 45도 회전");
        subMenu.add(0,5,0,"버튼 2배 확대");

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){
            case 1:
            linear.setBackgroundColor(Color.RED);
            return true;
            case 2:
                linear.setBackgroundColor(Color.GREEN);
                return true;
            case 3:
                linear.setBackgroundColor(Color.BLUE);
                return true;
            case 4:
                bt.setRotation(45);
                return true;
            case 5:
                bt.setScaleX(2);
                return true;
        }
        return true;
    }
}