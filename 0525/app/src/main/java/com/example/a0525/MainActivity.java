package com.example.a0525;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.GridLayout;
import android.widget.GridView;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {
GridView grid;
View dialog;
ImageView ivPoster, img;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("그리드뷰 영화 포스터");
        grid = findViewById(R.id.grid);
        //내부클래스를 호출해서 객체선언
        Myadapter adapter = new Myadapter(MainActivity.this); //20번 호출

        grid.setAdapter(adapter);

    }//onCreate

    class Myadapter extends BaseAdapter { //class 이거나 Abstract class
        Context context;
        Integer[] postId = {R.drawable.mov01, R.drawable.mov02,R.drawable.mov03,R.drawable.mov04,R.drawable.mov05,
                R.drawable.mov06,R.drawable.mov07,R.drawable.mov08,R.drawable.mov09,R.drawable.mov10,R.drawable.mov11,R.drawable.mov12,
                R.drawable.mov13,R.drawable.mov14,R.drawable.mov15,R.drawable.mov16,R.drawable.mov17,R.drawable.mov18,R.drawable.mov19,R.drawable.mov20,R.drawable.mov21,
                R.drawable.mov22,R.drawable.mov23,R.drawable.mov24
        };
        String[] title ={"써니", "완득이","괴물","라디오스티","비열한 거리","왕의 남자","아일랜드","웰컴투 동막골"};
        public Myadapter(){}
        public Myadapter(Context context){
            this.context = context;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) { //*
            img = new ImageView(MainActivity.this);
            img.setLayoutParams(new GridView.LayoutParams(300,350));
            img.setScaleType(ImageView.ScaleType.FIT_CENTER);
            img.setPadding(5,5,5,5);
            img.setImageResource(postId[position]);

            //이미지 선택시 다이얼로그 창이 열리도록 이벤트 처리
            final int pos = position;
            img.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog = View.inflate(MainActivity.this,
                            R.layout.dialog,null);
                    AlertDialog.Builder dlg = new AlertDialog.Builder(MainActivity.this);
                    ivPoster = dialog.findViewById(R.id.ivPoster);
                    //dialot.xml에 있는 이미지 위젯
                    ivPoster.setImageResource(postId[pos]);
                    dlg.setTitle(title[position]);
                    dlg.setIcon(R.drawable.movie_icon);
                    dlg.setNegativeButton("Close",null);
                    dlg.setView(dialog);
                    dlg.show();
                }
            });


            return img;
        }

        @Override
        public int getCount() { //*
            return postId.length;
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }
    }

}//MAin