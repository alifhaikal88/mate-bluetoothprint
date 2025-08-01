/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Class
 *  java.lang.Object
 */
package com.apm.insight.b;

import android.content.Context;
import com.apm.insight.b.b;
import com.apm.insight.b.h;

public class g {
    private static volatile g a;
    private static h c;
    private final b b;

    private g(Context context) {
        h h2;
        this.b = new b(context);
        c = h2 = new h(0);
        h2.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static g a(Context context) {
        if (a != null) return a;
        Class<g> class_ = g.class;
        synchronized (g.class) {
            if (a != null) return a;
            a = new g(context);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }

    public static h b() {
        return c;
    }

    public b a() {
        return this.b;
    }

    public void c() {
        this.b.a();
    }

    public void d() {
        this.b.b();
    }
}

