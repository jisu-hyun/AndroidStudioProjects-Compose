package com.example.a0925_listview;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.sql.Struct;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements View.OnClickListener,
        AdapterView.OnItemClickListener {

    Button btn_insert, btn_close;
    ListView lv;
    EditText editText01;

    List<String> items = new ArrayList<String>();
    ArrayAdapter adapter;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn_insert = findViewById(R.id.btn_insert);
        btn_close = findViewById(R.id.btn_close);
        lv = findViewById(R.id.list01);
        editText01 = findViewById(R.id.editText01);

        btn_insert.setOnClickListener(this);
        btn_close.setOnClickListener(this);

        adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1,items);
        lv.setAdapter(adapter);
    }

    @Override
    public void onClick(View view) {
        if(view.getId() == R.id.btn_insert) {
            items.add(editText01.getText().toString());
            editText01.setText("");
            adapter.notifyDataSetChanged();
        }
        if (view.getId() == R.id.btn_close){
            finish();
        }
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Toast.makeText(this, "click item = " , Toast.LENGTH_LONG).show();
    }
}