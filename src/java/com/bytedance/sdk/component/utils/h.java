/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  com.bytedance.sdk.component.g.a.a
 *  java.lang.Class
 *  java.lang.Object
 */
package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.g.a.a;

public class h {
    private static volatile Handler a;

    public static Handler a() {
        return a.a().b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Handler b() {
        if (a != null) return a;
        Class<h> class_ = h.class;
        synchronized (h.class) {
            if (a != null) return a;
            a = new Handler(Looper.getMainLooper());
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }
}

