package com.example.ch06_self6_2;


import android.app.TabActivity;
import android.os.Bundle;
import android.widget.TabHost;
@SuppressWarnings("deprecation")
public class MainActivity extends TabActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TabHost tabHost=getTabHost();

        TabHost.TabSpec tabSpecweb=tabHost.newTabSpec("web").setIndicator("웹");
        tabSpecweb.setContent(R.id.web);
        tabHost.addTab(tabSpecweb);
        TabHost.TabSpec tabSpecic =tabHost.newTabSpec("ic").setIndicator("안드로이드");
        tabSpecic.setContent(R.id.ic);
        tabHost.addTab(tabSpecic);
        TabHost.TabSpec tabSpeclol =tabHost.newTabSpec("lol").setIndicator("롤리팝");
        tabSpeclol.setContent(R.id.lol);
        tabHost.addTab(tabSpeclol);
        TabHost.TabSpec tabSpecrabbit =tabHost.newTabSpec("rabbit").setIndicator("토끼");
        tabSpecrabbit.setContent(R.id.rabbit);
        tabHost.addTab(tabSpecrabbit);
        tabHost.setCurrentTab(0);
    }
}

