/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.hardware.Sensor
 *  android.hardware.SensorEvent
 *  android.hardware.SensorEventListener
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 */
package com.mbridge.msdk.shake;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

public abstract class b
implements SensorEventListener {
    private int a = 0;
    private int b = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public long g = 0L;

    public b(int n2, int n3) {
        this.a = n2;
        this.b = n3;
    }

    public abstract void a();

    public void onAccuracyChanged(Sensor sensor, int n2) {
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        float f2;
        float f3;
        long l2;
        float[] arrf = sensorEvent.values;
        float f4 = -arrf[0];
        float f5 = -arrf[1];
        float f6 = -arrf[2];
        float f7 = this.d;
        if ((f7 != 0.0f && Math.abs((float)(f4 - f7)) > (float)this.a || (f3 = this.e) != 0.0f && Math.abs((float)(f5 - f3)) > (float)this.a || (f2 = this.f) != 0.0f && Math.abs((float)(f6 - f2)) > (float)this.a) && (l2 = System.currentTimeMillis()) - this.g > (long)this.b) {
            this.g = l2;
            this.a();
        }
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }
}

