/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Service
 *  android.content.Context
 *  android.content.Intent
 *  android.os.IBinder
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.applovin.impl.sdk.utils;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.Map;

public class AppKilledService
extends Service {
    public static final String ACTION_APP_KILLED = "com.applovin.app_killed";

    public IBinder onBind(Intent intent) {
        return null;
    }

    public int onStartCommand(Intent intent, int n2, int n3) {
        return 2;
    }

    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        AppLovinBroadcastManager.getInstance(this.getApplicationContext()).sendBroadcast(new Intent(ACTION_APP_KILLED), null);
        this.stopSelf();
    }
}

