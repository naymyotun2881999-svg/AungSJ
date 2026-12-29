package com.aungsj;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ProgressBar;
import android.widget.TextView;

import java.util.Random;

public class SplashActivity extends Activity {

    private TextView glitchText;
    private ProgressBar loader;
    private TextView statusText;
    private Handler handler = new Handler();
    private Random random = new Random();
    private int progress = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        glitchText = findViewById(R.id.glitchText);
        loader = findViewById(R.id.loader);
        statusText = findViewById(R.id.statusText);

        startGlitch();
        startLoading();
    }

    private void startGlitch() {
        Runnable glitchRunnable = new Runnable() {
            @Override
            public void run() {
                float dx = (random.nextInt(16) - 8);
                float dy = (random.nextInt(16) - 8);
                glitchText.setTranslationX(dx);
                glitchText.setTranslationY(dy);
                glitchText.setAlpha(0.7f + random.nextFloat() * 0.3f);
                handler.postDelayed(this, 60);
            }
        };
        handler.post(glitchRunnable);
    }

    private void startLoading() {
        Runnable loadRunnable = new Runnable() {
            @Override
            public void run() {
                progress += random.nextInt(7) + 2;
                if (progress > 100) progress = 100;
                loader.setProgress(progress);

                if (progress < 40) {
                    statusText.setText("INITIALIZING...");
                } else if (progress < 75) {
                    statusText.setText("LOADING ASSETS...");
                } else if (progress < 100) {
                    statusText.setText("INJECTING...");
                } else {
                    statusText.setText("ACCESS GRANTED");
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            startActivity(new Intent(SplashActivity.this, MainActivity.class));
                            finish();
                        }
                    }, 500);
                    return;
                }
                handler.postDelayed(this, 120);
            }
        };
        handler.postDelayed(loadRunnable, 300);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}