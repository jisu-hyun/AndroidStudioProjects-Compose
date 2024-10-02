package com.example.ch06_tabhost;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TabHost;

import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TabHost tabHost = findViewById(R.id.tabHost);

        //1번
        tabHost.setup(); // 새로운 명령문
        //3
        TabHost.TabSpec tabSpecmusic = tabHost.newTabSpec("music");
        tabSpecmusic.setIndicator("music");
        tabSpecmusic.setContent(R.id.tabsong);
        //2
        tabHost.addTab(tabSpecmusic);

        //3-2
        TabHost.TabSpec tabSpecsinger = tabHost.newTabSpec("singer");
        tabSpecsinger.setIndicator("singer");
        tabSpecsinger.setContent(R.id.tabsinger);
        //2-2
        tabHost.addTab(tabSpecsinger);

        //3-2
        TabHost.TabSpec tabSpecalbum = tabHost.newTabSpec("album");
        tabSpecalbum.setIndicator("album");
        tabSpecalbum.setContent(R.id.tabsinger);
        //2-2
        tabHost.addTab(tabSpecalbum);

    }
}