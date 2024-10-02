package com.example.booking;

import androidx.annotation.NonNull;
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

public class MainActivity extends AppCompatActivity {
    Button btnStart, btnEnd;
    Chronometer choro;
    CalendarView calendar;
    TimePicker timepicker;
    RadioButton rdocal, rdotime;
    TextView tvYear, tvMonth, tvday, tvhour, tvmin;
    int syear, smonth, sday, shour, smin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnStart = findViewById(R.id.btnStart);
        btnEnd =findViewById(R.id.btnEnd);
        choro =findViewById(R.id.chro);
        calendar =findViewById(R.id.calender);
        timepicker =findViewById(R.id.timepicker);
        rdocal =findViewById(R.id.rdoCal);
        rdotime =findViewById(R.id.rdoTime);
        tvYear =findViewById(R.id.tvyear);
        tvMonth =findViewById(R.id.tvmonth);
        tvday =findViewById(R.id.tvday);
        tvhour=findViewById(R.id.tvhour);
        tvmin=findViewById(R.id.tvmin);
        calendar.setVisibility(View.INVISIBLE);
        timepicker.setVisibility(View.INVISIBLE);
        calendar.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view,
                                            int year,
                                            int month,
                                            int dayOfMonth) {
                syear =year;
                smonth =month+1;
                sday = dayOfMonth;
            }
        });


        //버튼
        btnEnd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                choro.stop();
                choro.setTextColor(Color.BLUE);
                //시간정보가져오기
                tvYear.setText(Integer.toString(syear));
                tvMonth.setText(Integer.toString(smonth));
                tvday.setText(Integer.toString(sday));
                tvhour.setText(timepicker.getCurrentHour());
                tvmin.setText(timepicker.getCurrentMinute());
            }
        });
        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                choro.setBase(SystemClock.elapsedRealtime());
                choro.start();
                choro.setTextColor(Color.RED);
            }
        });



        rdocal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calendar.setVisibility(View.VISIBLE);
                timepicker.setVisibility(View.INVISIBLE);
            }
        });
        rdotime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calendar.setVisibility(View.INVISIBLE);
                timepicker.setVisibility(View.VISIBLE);
            }
        });
    }
}