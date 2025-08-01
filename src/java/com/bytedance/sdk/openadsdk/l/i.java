/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.hardware.Sensor
 *  android.hardware.SensorEventListener
 *  android.hardware.SensorManager
 *  android.os.Vibrator
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.l;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Vibrator;
import com.bytedance.sdk.openadsdk.l.f;

public class i {
    private static SensorManager a;

    private static int a(int n2) {
        if (n2 != 0 && n2 != 1 && n2 != 2 && n2 != 3) {
            return 2;
        }
        return n2;
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        ((Vibrator)context.getSystemService("vibrator")).vibrate(300L);
    }

    public static void a(Context context, SensorEventListener sensorEventListener) {
        if (sensorEventListener != null) {
            if (context == null) {
                return;
            }
            try {
                i.b(context).unregisterListener(sensorEventListener);
                return;
            }
            catch (Throwable throwable) {
                f.a("SensorHub", "stopListen error", throwable);
            }
        }
    }

    public static void a(Context context, SensorEventListener sensorEventListener, int n2) {
        if (sensorEventListener != null) {
            if (context == null) {
                return;
            }
            try {
                SensorManager sensorManager = i.b(context);
                sensorManager.registerListener(sensorEventListener, sensorManager.getDefaultSensor(1), i.a(n2));
                return;
            }
            catch (Throwable throwable) {
                f.a("SensorHub", "startListenAccelerometer error", throwable);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static SensorManager b(Context context) {
        if (a != null) return a;
        Class<i> class_ = i.class;
        synchronized (i.class) {
            if (a != null) return a;
            a = (SensorManager)context.getSystemService("sensor");
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }

    public static void b(Context context, SensorEventListener sensorEventListener, int n2) {
        if (sensorEventListener != null) {
            if (context == null) {
                return;
            }
            try {
                SensorManager sensorManager = i.b(context);
                sensorManager.registerListener(sensorEventListener, sensorManager.getDefaultSensor(4), i.a(n2));
                return;
            }
            catch (Throwable throwable) {
                f.a("SensorHub", "startListenGyroscope error", throwable);
            }
        }
    }
}

