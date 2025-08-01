/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.TrafficStats
 *  android.os.SystemClock
 *  java.lang.Exception
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.same.net;

import android.net.TrafficStats;
import android.os.SystemClock;

public final class a {
    private static long a;
    private static long b;
    private static long c;

    private a() {
    }

    public static a a() {
        return a.a;
    }

    public final void b() {
        a a2 = this;
        synchronized (a2) {
            if (a == 0L) {
                a = SystemClock.elapsedRealtime();
                c = TrafficStats.getTotalRxBytes();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c() {
        a a2 = this;
        synchronized (a2) {
            if (a != 0L && c != 0L) {
                long l2;
                long l3 = SystemClock.elapsedRealtime();
                long l4 = l3 - (l2 = a);
                if (l4 != 0L) {
                    try {
                        long l5;
                        b = TrafficStats.getTotalRxBytes() != -1L ? ((l5 = 1000L * (TrafficStats.getTotalRxBytes() - c) / l4) == 0L ? 1L : l5) : 0L;
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
                this.d();
            }
            return;
        }
    }

    public final void d() {
        a a2 = this;
        synchronized (a2) {
            c = 0L;
            a = 0L;
            return;
        }
    }

    public final long e() {
        return b;
    }

    private static final class a {
        private static a a = new a();
    }

}

