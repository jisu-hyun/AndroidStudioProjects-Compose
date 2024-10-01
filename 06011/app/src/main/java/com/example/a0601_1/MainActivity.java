package com.example.a0601_1;

import static com.example.a0601_1.R.*;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;

public class MainActivity extends AppCompatActivity {
Button btnMain,btngo;
EditText age;
RadioGroup group;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(layout.activity_main);
        age = findViewById(R.id.age);
        btnMain = findViewById(id.btnMain);

        btnMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,SecondActivity.class);
                String result = intent .getStringExtra("age");

                //세컨드는 디스가 아니라 클래스 써야댐 like 짐들
                //트럭 출발 해야댐 밑에는 트럭
                startActivity(intent);

            }
        });
        btngo = findViewById(R.id.btngo);
        group = findViewById(R.id.group);
        btngo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (group.getCheckedRadioButtonId()){
                    case id.rdo:
                        Intent intent2 = new Intent(getApplicationContext(),
                                SecondActivity.class);
                        startActivity(intent2);
                        break;
                    case id.rdothird:
                        Intent intent3 = new Intent(getApplicationContext(),
                                Third.class);
                }
            }
        });
    }
}