package com.example.a0601_3;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {
    EditText name,age;
    Button btnMain;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        name = findViewById(R.id.name);
        age= findViewById(R.id.age);
        btnMain = findViewById(R.id.btnMain);
        btnMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String irm = name.getText().toString();
                int nai = Integer.parseInt(age.getText().toString());

                Intent intent = new Intent(getApplicationContext(),s.class); //보내는 쪽 받는쪽 주소임

                intent.putExtra("msg1",irm);
                intent.putExtra("msg2",nai);

                startActivity(intent);
            }
        });
    }
}