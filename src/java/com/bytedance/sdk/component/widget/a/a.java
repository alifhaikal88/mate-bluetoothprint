/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 */
package com.bytedance.sdk.component.widget.a;

import com.bytedance.sdk.component.widget.a.b;

public class a {
    private static volatile a b;
    private volatile b a;

    private a() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a a() {
        if (b != null) return b;
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (b != null) return b;
            b = new a();
            // ** MonitorExit[var1] (shouldn't be in output)
            return b;
        }
    }

    public void a(b b2) {
        this.a = b2;
    }

    public b b() {
        return this.a;
    }
}

