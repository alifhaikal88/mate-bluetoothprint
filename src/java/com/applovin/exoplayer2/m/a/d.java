/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.hardware.Sensor
 *  android.hardware.SensorEvent
 *  android.hardware.SensorEventListener
 *  android.hardware.SensorManager
 *  android.opengl.Matrix
 *  android.view.Display
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.System
 */
package com.applovin.exoplayer2.m.a;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.applovin.exoplayer2.m.a.c;

final class d
implements SensorEventListener {
    private final float[] a;
    private final float[] b;
    private final float[] c;
    private final float[] d;
    private final Display e;
    private final a[] f;
    private boolean g;

    private void a(float[] arrf) {
        if (!this.g) {
            c.a(this.c, arrf);
            this.g = true;
        }
        float[] arrf2 = this.b;
        System.arraycopy((Object)arrf, (int)0, (Object)arrf2, (int)0, (int)arrf2.length);
        Matrix.multiplyMM((float[])arrf, (int)0, (float[])this.b, (int)0, (float[])this.c, (int)0);
    }

    private void a(float[] arrf, float f2) {
        a[] arra = this.f;
        int n2 = arra.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            arra[i2].a(arrf, f2);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(float[] arrf, int n2) {
        if (n2 == 0) return;
        int n3 = 130;
        int n4 = 129;
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) throw new IllegalStateException();
                n4 = 1;
            } else {
                n3 = 129;
                n4 = 130;
            }
        } else {
            n3 = 2;
        }
        float[] arrf2 = this.b;
        System.arraycopy((Object)arrf, (int)0, (Object)arrf2, (int)0, (int)arrf2.length);
        SensorManager.remapCoordinateSystem((float[])this.b, (int)n3, (int)n4, (float[])arrf);
    }

    private float b(float[] arrf) {
        SensorManager.remapCoordinateSystem((float[])arrf, (int)1, (int)131, (float[])this.b);
        SensorManager.getOrientation((float[])this.b, (float[])this.d);
        return this.d[2];
    }

    private static void c(float[] arrf) {
        Matrix.rotateM((float[])arrf, (int)0, (float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
    }

    public void onAccuracyChanged(Sensor sensor, int n2) {
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector((float[])this.a, (float[])sensorEvent.values);
        this.a(this.a, this.e.getRotation());
        float f2 = this.b(this.a);
        d.c(this.a);
        this.a(this.a);
        this.a(this.a, f2);
    }

    public static interface a {
        public void a(float[] var1, float var2);
    }

}

