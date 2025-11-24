package com.example.eventspace;

import android.app.Application;
import com.example.eventspace.api.ApiClient;

public class EventSpaceApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        ApiClient.init(this);
    }
}
