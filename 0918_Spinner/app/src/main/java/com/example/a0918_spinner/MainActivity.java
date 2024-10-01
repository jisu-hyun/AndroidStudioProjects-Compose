package com.example.a0918_spinner;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    Spinner spin;
    TextView text01;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spin = (Spinner) findViewById(R.id.spinner);
        text01 = (TextView) findViewById(R.id.textView01);

        spin.setOnItemSelectedListener(this); //선택된 리스트항목을 리스너에 연결
    }


    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        if(count != spin.getSelectedItemId()) {
            TextView temp = (TextView) spin.getSelectedView();
            text01.setText(temp.getText());
        } else {
            text01.setText("");
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
}