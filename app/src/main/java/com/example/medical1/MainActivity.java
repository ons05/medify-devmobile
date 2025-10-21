package com.example.medical1;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView progressText;
    private int progressStatus = 0;
    private Handler handler = new Handler();
    private boolean isRunning = true;
    private Thread progressThread;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        progressBar = findViewById(R.id.progressBar);
        progressText = findViewById(R.id.progressText);

        startProgress();
    }

    private void startProgress() {
        progressThread = new Thread(() -> {
            while (progressStatus < 100 && isRunning) {
                progressStatus++;

                handler.post(() -> {
                    progressBar.setProgress(progressStatus);
                    progressText.setText(progressStatus + "%");

                    if (progressStatus >= 100) {
                        navigateToNextActivity();
                    }
                });

                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    break; // Sortir de la boucle si interrompu
                }
            }
        });
        progressThread.start();
    }

    private void navigateToNextActivity() {
        Intent intent = new Intent(MainActivity.this, HomeActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onPause() {
        super.onPause();
        isRunning = false;
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!isRunning && progressStatus < 100) {
            isRunning = true;
            startProgress();
        } else if (progressStatus >= 100) {
            navigateToNextActivity();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        isRunning = false;
        if (progressThread != null) {
            progressThread.interrupt();
        }
        handler.removeCallbacksAndMessages(null);
    }
}