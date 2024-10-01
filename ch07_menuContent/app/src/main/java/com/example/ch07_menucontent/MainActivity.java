package com.example.ch07_menucontent;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends AppCompatActivity {
LinearLayout linear;
Button bt1,bt2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        linear = findViewById(R.id.linear);
        bt1 = findViewById(R.id.bt1);
        bt2 = findViewById(R.id.bt2);
        registerForContextMenu(bt1);
        registerForContextMenu(bt2);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        if(v == bt1) {
            MenuInflater mInflator = getMenuInflater();
            mInflator.inflate(R.menu.menu1,menu);
        }
        if(v == bt2) {
            MenuInflater mInflator = getMenuInflater();
            mInflator.inflate(R.menu.menu2,menu);
        }
    }
    //method3

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        super.onContextItemSelected(item);
        switch (item.getItemId()) {
            case R.id.pink:
                linear.setBackgroundColor(Color.MAGENTA);
                break;
            case R.id.skyblue:
                linear.setBackgroundColor(Color.BLUE);
                break;
            case R.id.rotate:
                bt1.setRotation(45);
                break;
            case R.id.size:
                bt1.setRotation(45);
                break;


        }

        return true;
    }
}