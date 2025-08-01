/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.hardware.Sensor
 *  android.hardware.SensorEvent
 *  android.hardware.SensorEventListener
 *  android.hardware.SensorManager
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.sdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.o;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class k
implements SensorEventListener,
AppLovinBroadcastManager.Receiver {
    private final o a;
    private final SensorManager b;
    private final Sensor c;
    private final a d;
    private float e;

    public k(o o2, a a2) {
        SensorManager sensorManager;
        this.a = o2;
        this.b = sensorManager = (SensorManager)o.au().getSystemService("sensor");
        this.c = sensorManager.getDefaultSensor(1);
        this.d = a2;
    }

    public void a() {
        this.b.unregisterListener((SensorEventListener)this);
        this.b.registerListener((SensorEventListener)this, this.c, (int)TimeUnit.MILLISECONDS.toMicros(50L));
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
    }

    public void b() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.b.unregisterListener((SensorEventListener)this);
    }

    public void onAccuracyChanged(Sensor sensor, int n2) {
    }

    @Override
    public void onReceive(Intent intent, Map<String, Object> map) {
        String string2 = intent.getAction();
        if ("com.applovin.application_paused".equals((Object)string2)) {
            this.b.unregisterListener((SensorEventListener)this);
            return;
        }
        if ("com.applovin.application_resumed".equals((Object)string2)) {
            this.a();
        }
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            float f2;
            float f3 = Math.max((float)Math.min((float)(sensorEvent.values[2] / 9.81f), (float)1.0f), (float)-1.0f);
            float f4 = this.e;
            this.e = f2 = f4 * 0.5f + f3 * 0.5f;
            if (f4 < 0.8f && f2 > 0.8f) {
                this.d.f();
                return;
            }
            if (f4 > -0.8f && f2 < -0.8f) {
                this.d.e();
            }
        }
    }

    public static interface a {
        public void e();

        public void f();
    }

}

