/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 */
package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

public class ab {
    public long a;
    private long b;

    private ab(boolean bl) {
        if (bl) {
            this.d();
        }
    }

    public static ab a() {
        return new ab(true);
    }

    public static ab b() {
        return new ab(false);
    }

    public long a(ab ab2) {
        return Math.abs((long)(ab2.b - this.b));
    }

    public long c() {
        return SystemClock.elapsedRealtime() - this.b;
    }

    public void d() {
        this.a = System.currentTimeMillis();
        this.b = SystemClock.elapsedRealtime();
    }

    public boolean e() {
        return this.b > 0L;
    }

    public String toString() {
        return String.valueOf((long)this.a);
    }
}

