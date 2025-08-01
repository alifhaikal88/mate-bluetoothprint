/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.opengl.Matrix
 *  com.applovin.exoplayer2.l.af
 *  java.lang.Math
 *  java.lang.Object
 */
package com.applovin.exoplayer2.m.a;

import android.opengl.Matrix;
import com.applovin.exoplayer2.l.af;

final class c {
    private final af<float[]> a;
    private boolean b;

    public static void a(float[] arrf, float[] arrf2) {
        Matrix.setIdentityM((float[])arrf, (int)0);
        float f2 = (float)Math.sqrt((double)(arrf2[10] * arrf2[10] + arrf2[8] * arrf2[8]));
        arrf[0] = arrf2[10] / f2;
        arrf[2] = arrf2[8] / f2;
        arrf[8] = -arrf2[8] / f2;
        arrf[10] = arrf2[10] / f2;
    }

    public void a() {
        this.a.a();
        this.b = false;
    }

    public void a(long l2, float[] arrf) {
        this.a.a(l2, (Object)arrf);
    }
}

