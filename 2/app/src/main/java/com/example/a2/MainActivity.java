package com.example.a2;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.Chronometer;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.ViewFlipper;

public class MainActivity extends AppCompatActivity {
    ViewFlipper vf;
    Button btnStart, btnEnd;
    TimePicker timePicker;
    Chronometer chronometer;
    CalendarView calender;
    RadioButton rdocal, rdotime;
    TextView tvyear, tvmonth, tvhour, tvday, tvmin;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnStart = findViewById(R.id.btnStart);
        btnEnd = findViewById(R.id.btnstop);
        chronometer = findViewById(R.id.chronometer);
        calender = findViewById(R.id.calender);
        timePicker = findViewById(R.id.timepicker;
        rdocal = findViewById(R.id.rdoCal);
        rdotime = findViewById(R.id.rdoTime);
        tvyear = findViewById(R.id.tvyear);
        tvmonth = findViewById(R.id.tvmonth);


        tvday = findViewById(R.id.tvday);
        tvhour =findViewById(R.id.tvhour);
        tvmin = findViewById(R.id.tvminute);


        rdocal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calender.setOnClickListener();
            }
        });

        btnEnd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                chronometer.stop();
                chronometer.setTextColor(Color.BLUE);
                //시간정보 가져오기
                tvyear.setText(Integer.toString(syear));
                tvmonth.setText(Integer.toString(smonth));
                tvday.setText(Integer.toString(sday));
                tvhour.setText(timePicker.getChildCount());
                tvmin.setText(timePicker.getChildCount());


            }
        });

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                choro.setBase(SystemClock.elapsedRealtime());
                choro.start();
            }
        });

    }
}






