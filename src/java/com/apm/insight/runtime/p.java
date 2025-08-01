/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.HandlerThread
 *  com.apm.insight.runtime.u
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import com.apm.insight.runtime.u;

public class p {
    private static volatile u a;
    private static volatile Handler b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static HandlerThread a() {
        if (a != null) return a.c();
        Class<p> class_ = p.class;
        synchronized (p.class) {
            if (a != null) return a.c();
            a = new u("default_npth_thread");
            a.b();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a.c();
        }
    }

    public static u b() {
        if (a == null) {
            p.a();
        }
        return a;
    }
}

