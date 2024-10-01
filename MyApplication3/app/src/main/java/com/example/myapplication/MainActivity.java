package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    TextView text1, text2;
    Switch switch1;
    RadioGroup group;

    RadioButton ad, roid, android;
    Button button1, button2;
    ImageView img;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("안드로이드 사진 보기");

        text1 = (TextView) findViewById(R.id.text1);
        switch1 = (Switch) findViewById(R.id.switch1);

        text2 = (TextView) findViewById(R.id.text2);
        group = (RadioGroup) findViewById(R.id.group);
        ad = (RadioButton) findViewById(R.id.ad);
        roid = (RadioButton) findViewById(R.id.roid);
        android = (RadioButton) findViewById(R.id.android);

        button1 = (Button) findViewById(R.id.button1);
        button2 = (Button) findViewById(R.id.button2);

        img = (ImageView) findViewById(R.id.img);

        switch1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (switch1.isChecked() == true) {
                    text2.setVisibility(View.VISIBLE);
                    group.setVisibility(View.VISIBLE);
                    button1.setVisibility(View.VISIBLE);
                    button2.setVisibility(View.VISIBLE);
                    img.setVisibility(View.VISIBLE);
                } else {
                    text2.setVisibility(View.INVISIBLE);
                    group.setVisibility(View.INVISIBLE);
                    button1.setVisibility(View.INVISIBLE);
                    button2.setVisibility(View.INVISIBLE);
                    img.setVisibility(View.INVISIBLE);
                }
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (group.getCheckedRadioButtonId()){
                    case R.id.ad:
                        img.setImageResource(R.drawable.ad);
                        Toast.makeText(getApplicationContext(),
                                "안드로이드11.0이 선택되었습니다.", Toast.
                                        LENGTH_SHORT).show();
                        break;
                    case R.id.roid:
                        img.setImageResource(R.drawable.roid);
                        Toast.makeText(getApplicationContext(),
                                "안드로이드12.0이 선택되었습니다.", Toast.
                                        LENGTH_SHORT).show();
                        break;
                    case R.id.android:
                        img.setImageResource(R.drawable.android);
                        Toast.makeText(getApplicationContext(),
                                "안드로이드13.0이 선택되었습니다.", Toast.
                                        LENGTH_SHORT).show();
                        break;
                    default:
                        Toast.makeText(getApplicationContext(), "안드로이드를 먼저 선택하세요", Toast.
                                LENGTH_SHORT).show();
                }
            }
        });

    }
}
