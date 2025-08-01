/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.e.a.g;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

public class a {
    private static volatile HandlerThread a = new HandlerThread("csj_ad_log", 10);
    private static volatile Handler b;
    private static int c = 3000;

    static {
        a.start();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Handler a() {
        if (a != null && a.isAlive()) {
            if (b != null) return b;
            Class<a> class_ = a.class;
            synchronized (a.class) {
                if (b != null) return b;
                b = new Handler(a.getLooper());
                // ** MonitorExit[var2] (shouldn't be in output)
                return b;
            }
        }
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (a != null) {
                if (a.isAlive()) return b;
            }
            a = new HandlerThread("csj_init_handle", -1);
            a.start();
            b = new Handler(a.getLooper());
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return b;
        }
    }

    public static int b() {
        if (c <= 0) {
            c = 3000;
        }
        return c;
    }
}

