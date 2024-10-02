package com.example.ch07dialog2;
//연습문제 326p 6번
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    RadioGroup group;
    Button click;
    ImageView img;
    View dialogv;
    TextView animal;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        dialogv =View.inflate(MainActivity.this,
                R.layout.dialog,null);
        img =dialogv.findViewById(R.id.img);
        animal =dialogv.findViewById(R.id.animal);
        group =findViewById(R.id.group);
        click = findViewById(R.id.click);
        click.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dlg
                        = new AlertDialog.Builder(MainActivity.this);
                dlg.setView(dialogv);
                //dlg.setTitle("title");
                switch (group.getCheckedRadioButtonId()){
                    case R.id.rdocat:
                        img.setImageResource(R.drawable.cat);
                        animal.setText("CAT");
                        dlg.setTitle("cat ~~~");
                        break;
                    case R.id.rdodog:
                        img.setImageResource(R.drawable.dog);
                        animal.setText("Dog");
                        dlg.setMessage("Dog ~~~");
                        break;
                }
                dlg.setPositiveButton("ok", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        ((ViewGroup) )
                    }
                });

                dlg.show();
            }
        });
    }
}