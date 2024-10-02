package com.example.ch07dialog;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
TextView tvname, tvemail,tvmsg,tvmajor, tvadd;
Button click;
View dialogv, toastv;
EditText editname, editemail,editmajor, editadd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvemail=findViewById(R.id.tvemail);
        tvname =findViewById(R.id.tvname);
        click=findViewById(R.id.click);
        tvmajor=findViewById(R.id.tvmajor);
        tvadd=findViewById(R.id.tvadd);

        editemail=dialogv.findViewById(R.id.editemail);
        editname=dialogv.findViewById(R.id.editname);
        editmajor=dialogv.findViewById(R.id.editmajor);
        editadd=dialogv.findViewById(R.id.editadd);
        // 다이어로그창 띄우기

        dialogv=View.inflate(MainActivity.this,R.layout.dialogv,null);
        toastv=View.inflate(MainActivity.this,R.layout.toastv,null);
        tvmsg=toastv.findViewById(R.id.tvmsg);


        click.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //1. 대화상자 만들기
                AlertDialog.Builder dlg = new AlertDialog.Builder(MainActivity.this);
                dlg.setTitle("입력칭");
                dlg.setView(dialogv);
                dlg.show();

                //2.확인
                dlg.setPositiveButton("ok", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        String name = editname.getText().toString();
                        tvname.setText(" "+name);
                        tvname.setTextColor(Color.BLUE);
                        tvemail.setText(editemail.getText().toString());
                        tvemail.setTextColor(Color.GREEN);
                        tvadd.setText(editadd.getText().toString());
                        tvmajor.setText(editmajor.getText().toString());
                    }
                });
                dlg.setNegativeButton("cancle", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        Toast toast = new Toast(MainActivity.this);
                        toast.setView(toastv);
                        tvmsg.setText("cancle");
                        toast.show();
                    }
                });
                dlg.show();
            }
        });


    }
}

