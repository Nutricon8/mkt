package com.codespear.mkt;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.MobileAds;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);


        MobileAds.initialize(SplashActivity.this);

        new Handler().postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, PromptActivity.class);
            finish();
            startActivity(intent);
        }, 1000);
    }
}