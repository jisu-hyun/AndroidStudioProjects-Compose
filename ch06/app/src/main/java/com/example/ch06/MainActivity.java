package com.example.ch06;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.MultiAutoCompleteTextView;

public class MainActivity extends AppCompatActivity {
    //멤버변수 자리

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //1번
        AutoCompleteTextView auto = (AutoCompleteTextView)  findViewById(R.id.autoCompleteTextView1);
        //2번
        String[] items = { "CSI-뉴욕","CSI-라스베가스","CSI-마이애미","Friends","Fringe","Lost" };
        //3번
        //밑에 코드는 1번과 2번을 연결해주는 어레이 어댑터
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_dropdown_item_1line,items);
        //4번
        auto.setAdapter(adapter);

        MultiAutoCompleteTextView multi = (MultiAutoCompleteTextView) findViewById(R.id.multiAuotoCompleteTextView1);
        //token : 단어의 단위
        MultiAutoCompleteTextView.CommaTokenizer token = new MultiAutoCompleteTextView.CommaTokenizer();
        multi.setTokenizer(token);
        multi.setAdapter(adapter);
    }
}