package com.app.videoeditor;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    LinearLayout container, conatiner2, conatiner3, container4;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        container = findViewById(R.id.banner_layout);
        AdController.largeBannerAd(MainActivity.this,container);

        conatiner2 = findViewById(R.id.banner);
        AdController.loadBannerAd(MainActivity.this,conatiner2);

        AdController.loadInterAd(MainActivity.this);

        conatiner3 = findViewById(R.id.next_activity1);
        conatiner3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AdController.adCounter++;
                AdController.showInterAd(MainActivity.this, null, 0);

            }
        });

        container4 = findViewById(R.id.next_activity2);
        container4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AdController.showInterOneAd(MainActivity.this);
            }
        });

    }
}