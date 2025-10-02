package com.example.lightheadapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.view.View;

public class MainActivity extends AppCompatActivity {
    Button button, buttonStart,buttonStop;
    RelativeLayout bgElement;
    Handler handler = new Handler();
    int[] colors = {Color.RED, Color.BLUE, Color.WHITE};
    int currentIndex = 0;
    boolean isRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bgElement = findViewById(R.id.activity_main);
        bgElement.setBackgroundColor(Color.WHITE);
        myButtonListenerMethod();

        buttonStart = findViewById(R.id.buttonStart);
        buttonStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isRunning) {
                    isRunning = true;
                    startColorLoop();
                }
            }
        });

        buttonStop = findViewById(R.id.buttonStop);
        buttonStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopColorLoop();
            }
        });
    }

    public void myButtonListenerMethod() {
        button = findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int color = ((ColorDrawable) bgElement.getBackground()).getColor();
                if (color == Color.RED) {
                    bgElement.setBackgroundColor(Color.BLUE);
                } else {
                    bgElement.setBackgroundColor(Color.RED);
                }
            }
        });
    }

    private void startColorLoop() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                bgElement.setBackgroundColor(colors[currentIndex]);
                currentIndex = (currentIndex + 1) % colors.length; // loop colors
                if (isRunning) {
                    handler.postDelayed(this, 1000); // repeat every 1 second
                }
            }
        }, 0);
    }

    private void stopColorLoop() {
        isRunning = false;
        handler.removeCallbacks(null);
    }
}
