package com.example.zad27milyukov;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    public boolean started = false;
    public boolean finished = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void Start (View view) {
        Button button = (Button) findViewById(R.id.button4);
        if(!finished){
            if(!started){
                button.setBackgroundColor(Color.RED); //red
                button.setText("Пауза");
                started = true;
            }
            else if(started) {
                button.setBackgroundColor(Color.GREEN); //green
                button.setText("Старт");
                started = false;
            }
        }
    }
    public void Drive1(View view) {
        Button button = (Button) findViewById(R.id.buttonst);
        View Car = (View) findViewById(R.id.imageView2);
        TextView result = (TextView)findViewById(R.id.textView);
        if(started && !finished) {
            ViewGroup.MarginLayoutParams margin = (ViewGroup.MarginLayoutParams)Car.getLayoutParams();
            margin.leftMargin += 40;
            margin.rightMargin -= 40;
            Car.requestLayout();
            if(margin.rightMargin <= -1600){
                result.setText("Победа 1 игрока");
                result.bringToFront();
                button.setText("Заново");
                result.setTextColor(0xfff00000);
                finished = true;
            }
        }
    }

    public void Drive2(View view) {
        Button button = (Button) findViewById(R.id.button5);
        View Car = (View) findViewById(R.id.imageView3);
        TextView result = (TextView) findViewById(R.id.textView);
        if(started && !finished) {
            ViewGroup.MarginLayoutParams margin = (ViewGroup.MarginLayoutParams) Car.getLayoutParams();
            margin.leftMargin += 40;
            margin.rightMargin -= 40;
            Car.requestLayout();
            if(margin.rightMargin <= -1600){
                result.setText("Победа 2 игрока");
                result.bringToFront();
                button.setText("Заново");
                result.setTextColor(0xfff00000);
                finished = true;
            }
        }
    }
}