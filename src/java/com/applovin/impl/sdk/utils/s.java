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
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.Float
 *  java.lang.Integer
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
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.c.c;
import com.applovin.impl.sdk.o;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class s
implements SensorEventListener,
AppLovinBroadcastManager.Receiver {
    private final int a;
    private final float b;
    private final SensorManager c;
    private final Sensor d;
    private final Sensor e;
    private final o f;
    private float[] g;
    private float h;

    public s(o o2) {
        SensorManager sensorManager;
        this.f = o2;
        this.c = sensorManager = (SensorManager)o.au().getSystemService("sensor");
        this.d = sensorManager.getDefaultSensor(9);
        this.e = sensorManager.getDefaultSensor(4);
        this.a = (Integer)o2.a(b.eH);
        this.b = ((Float)o2.a(b.eG)).floatValue();
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
    }

    public void a() {
        this.c.unregisterListener((SensorEventListener)this);
        if (this.f.H().a(b.eE).booleanValue()) {
            this.c.registerListener((SensorEventListener)this, this.d, (int)TimeUnit.MILLISECONDS.toMicros((long)this.a));
        }
        if (this.f.H().a(b.eF).booleanValue()) {
            this.c.registerListener((SensorEventListener)this, this.e, (int)TimeUnit.MILLISECONDS.toMicros((long)this.a));
        }
    }

    public float b() {
        return this.h;
    }

    public float c() {
        float[] arrf = this.g;
        if (arrf == null) {
            return 0.0f;
        }
        return (float)Math.toDegrees((double)Math.acos((double)(arrf[2] / 9.81f)));
    }

    public void onAccuracyChanged(Sensor sensor, int n2) {
    }

    @Override
    public void onReceive(Intent intent, Map<String, Object> map) {
        String string2 = intent.getAction();
        if ("com.applovin.application_paused".equals((Object)string2)) {
            this.c.unregisterListener((SensorEventListener)this);
            return;
        }
        if ("com.applovin.application_resumed".equals((Object)string2)) {
            this.a();
        }
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 9) {
            this.g = sensorEvent.values;
            return;
        }
        if (sensorEvent.sensor.getType() == 4) {
            float f2;
            this.h = f2 = this.h * this.b;
            this.h = f2 + (Math.abs((float)sensorEvent.values[0]) + Math.abs((float)sensorEvent.values[1]) + Math.abs((float)sensorEvent.values[2]));
        }
    }
}

