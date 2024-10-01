package com.example.a0925_gridview;

import androidx.appcompat.app.AppCompatActivity;



import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ListAdapter;

public class MainActivity extends AppCompatActivity {

    public static Integer[] mThumbIds = {R.drawable.a1, R.drawable.a2, R.drawable.a3,R.drawable.a4,R.drawable.a5,
            R.drawable.a6, R.drawable.a7, R.drawable.a8,R.drawable.a9,R.drawable.a10,
            R.drawable.a10, R.drawable.a11, R.drawable.a13,R.drawable.a14};

    GridView grid01;
    Button btn01;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        grid01 = findViewById(R.id.grid01);
        btn01 = findViewById(R.id.btn01);

        grid01.setNumColumns(3);
        grid01.setColumnWidth(GridView.AUTO_FIT);
        grid01.setVerticalSpacing(10);
        grid01.setHorizontalSpacing(10);
        grid01.setGravity(Gravity.CENTER);
        grid01.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);

        grid01.setAdapter(new ImageAdapter(this));
    }

    private class ImageAdapter extends BaseAdapter {
        private ImageAdapter(Context context) {
            mContext = context;
        }

        @Override
        public int getCount() {
            return mThumbIds.length;
        }

        @Override
        public Object getItem(int i) {
            return null;
        }

        @Override
        public long getItemId(int i) {
            return mThumbIds[i];
        }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {
            return null;
        }
    }
}