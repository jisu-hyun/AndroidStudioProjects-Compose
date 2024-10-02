package com.example.self2_7;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
Button btn1, btn2;
RadioGroup group;
RadioButton ma, who;
ImageView img;
EditText edit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn1 = (Button) findViewById(R.id.btn1);
        btn2 = (Button) findViewById(R.id.btn2);
        group = (RadioGroup) findViewById(R.id.group);
        ma = (RadioButton) findViewById(R.id.ma);
        who = (RadioButton) findViewById(R.id.who);
        img = (ImageView) findViewById(R.id.img);
        edit = (EditText) findViewById(R.id.edit);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Toast.makeText(getApplicationContext(),edit.getText(), Toast.
                                LENGTH_SHORT).show();
            }
        });
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = edit.getText().toString();
                Intent mIntent =new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(mIntent);
            }
        });
        group.setOnCheckedChangeListener(RadioGroup group, int CheckedId); {
            switch (group.getCheckedRadioButtonId()) {
                case R.id.andp


            }

        }
    }
}