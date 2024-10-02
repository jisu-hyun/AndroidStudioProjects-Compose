package com.example.a0918_grid;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements View.OnClickListener,
                                                                AdapterView.OnItemClickListener {

    Button btn01;
    ListView lv;
    private String[] list_items ={"item01", "item02", "item04","item05","item06","item07"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);package com.example.a0918_grid;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

        public class MainActivity extends AppCompatActivity implements View.OnClickListener,
                AdapterView.OnItemClickListener {

            Button btn01;
            ListView lv;
            private String[] list_items ={"item01", "item02", "item04","item05","item06","item07"};

            @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_main);
                btn01 = findViewById(R.id.button1);
                btn01.setOnClickListener(this);

                lv = findViewById(R.id.list01);
                ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,list_items);
                lv.setAdapter(adapter);
            }

            @Override
            public void onClick(View v) {
                finish();
            }

            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(this, "click item = " + list_items[position], Toast.LENGTH_LONG).show();
            }
        }
        setContentView(R.layout.activity_main);
        btn01 = findViewById(R.id.button1);
        btn01.setOnClickListener(this);

        lv = findViewById(R.id.list01);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,list_items);
        lv.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {
        finish();
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Toast.makeText(this, "click item = " + list_items[position], Toast.LENGTH_LONG).show();
    }
}