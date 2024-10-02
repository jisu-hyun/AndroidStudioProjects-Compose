package com.example.project4_2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;


public class MainActivity extends AppCompatActivity {
    CheckBox check;
    RadioGroup group;
    RadioButton dog, cat, rabbit;
    TextView text, descr;
    Button btn;
    ImageView img;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("애완동물선호도");
        check = findViewById(R.id.check);
        text = findViewById(R.id.descr);
        descr = findViewById(R.id.descr);
        group = findViewById(R.id.group);
        btn = findViewById(R.id.btn);
        img = findViewById(R.id.img);

        check.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(check.isChecked()){
                    text.setVisibility(View.VISIBLE);
                    group.setVisibility(View.VISIBLE);
                    btn.setVisibility(View.VISIBLE);
                    img.setVisibility(View.VISIBLE);
                    descr.setVisibility(View.VISIBLE);
                }
                else{
                    text.setVisibility(View.INVISIBLE);
                    group.setVisibility(View.INVISIBLE);
                    btn.setVisibility(View.INVISIBLE);
                    img.setVisibility(View.VISIBLE);
                    descr.setVisibility(View.VISIBLE);
                }


            }
        });

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (group.getCheckedRadioButtonId()){
                    case R.id.dog:
                        img.setImageResource(R.drawable.dog);
                        descr.setText("name:콩이 age:2 type:푸들");
                        Toast.makeText(getApplicationContext(),
                                "dog가 선택되었습니다.", Toast.
                                        LENGTH_SHORT).show();
                        break;
                    case R.id.cat:
                        img.setImageResource(R.drawable.cat);
                        descr.setText("name:냥이 age:1 type:몰라요");
                        Toast.makeText(getApplicationContext(),
                                "cat이 선택되었습니다.", Toast.
                                        LENGTH_SHORT).show();
                        break;
                    case R.id.rabbit:
                        img.setImageResource(R.drawable.rabbit);
                        descr.setText("name:토깽이 age:4 type:토끼");
                        Toast.makeText(getApplicationContext(),
                                "rabbit이 선택되었습니다.", Toast.
                                        LENGTH_SHORT).show();
                        break;
                    default:
                        Toast.makeText(getApplicationContext(), "동물을 먼저 선택하세요", Toast.
                                LENGTH_SHORT).show();
                }
            }
        });

    }
}