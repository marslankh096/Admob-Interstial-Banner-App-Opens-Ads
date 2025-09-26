package com.app.videoeditor;

import android.app.Application;

public class MyApp extends Application {

    AppOpenManager appOpenManager;

    @Override
    public void onCreate() {
        super.onCreate();

        AdController.initAd(this);

        appOpenManager = new AppOpenManager(this);
    }
}
