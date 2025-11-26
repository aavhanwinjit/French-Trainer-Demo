package com.example.frenchtrainerapp;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    Button blackBtn, greenBtn, purpleBtn, redBtn, yellowBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        blackBtn = findViewById(R.id.black);
        greenBtn = findViewById(R.id.green);
        purpleBtn = findViewById(R.id.purple);
        redBtn = findViewById(R.id.red);
        yellowBtn = findViewById(R.id.yellow);

        blackBtn.setOnClickListener(this);
        greenBtn.setOnClickListener(this);
        purpleBtn.setOnClickListener(this);
        redBtn.setOnClickListener(this);
        yellowBtn.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int clickedButtonIt = v.getId();

        if (clickedButtonIt == R.id.black) {
            playSound(R.raw.black);
        } else if (clickedButtonIt == R.id.green) {
            playSound(R.raw.green);
        } else if (clickedButtonIt == R.id.purple) {
            playSound(R.raw.purple);
        } else if (clickedButtonIt == R.id.red) {
            playSound(R.raw.red);
        } else if (clickedButtonIt == R.id.yellow) {
            playSound(R.raw.yellow);
        }

    }

    public void playSound(int id) {
        MediaPlayer mediaPlayer = MediaPlayer.create(
                getApplicationContext(),
                id
        );

        mediaPlayer.start();
    }
}