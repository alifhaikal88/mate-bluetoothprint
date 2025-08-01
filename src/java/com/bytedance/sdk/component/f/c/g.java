/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.f.c.a
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.util.HashMap
 */
package com.bytedance.sdk.component.f.c;

import android.content.Context;
import com.bytedance.sdk.component.f.c.a;
import com.bytedance.sdk.component.f.c.e;
import java.util.HashMap;

public class g {
    private static volatile g a;
    private static HashMap<Integer, e> b;
    private static HashMap<Integer, a> c;

    private g() {
        b = new HashMap();
        c = new HashMap();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static g a() {
        Class<g> class_ = g.class;
        synchronized (g.class) {
            if (a != null) return a;
            class_ = g.class;
            synchronized (g.class) {
                if (a != null) return a;
                a = new g();
                // ** MonitorExit[var3] (shouldn't be in output)
                return a;
            }
        }
    }

    public a a(int n2, Context context) {
        a a2 = (a)c.get((Object)n2);
        if (a2 == null) {
            a2 = new a(context, n2);
            c.put((Object)n2, (Object)a2);
        }
        return a2;
    }

    public e a(int n2) {
        e e2 = (e)b.get((Object)n2);
        if (e2 == null) {
            e2 = new e(n2);
            b.put((Object)n2, (Object)e2);
        }
        return e2;
    }
}

