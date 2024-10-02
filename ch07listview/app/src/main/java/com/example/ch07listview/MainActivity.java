package com.example.ch07listview;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
//11장
    ListView listView;
    EditText input;
    Button click;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listView=findViewById(R.id.listview); //1번 위젯
        //2번 문자열
        // String mid[] = {"summer","winter","spring"};
        ArrayList<String> mid = new ArrayList<String>();
        input = findViewById(R.id.input);

        //3번 1번2번을 영결해줄 다리가 필요함
        ArrayAdapter<String> adapter =
                new ArrayAdapter<String>(MainActivity.this,android.R.layout.simple_list_item_1,mid);
        //4번 리스트에 연결하기
        listView.setAdapter(adapter);

        click.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String data = input.getText().toString();
                mid.add(data);
                adapter.notifyDataSetChanged();
                input.setText("");
            }
        });
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public boolean onItemClick(AdapterView<?> parent, View view, int position, long id) {
                
            }
        });
    }
}