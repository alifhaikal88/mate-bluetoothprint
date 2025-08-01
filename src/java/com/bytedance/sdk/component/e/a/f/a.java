/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.Class
 *  java.lang.Object
 */
package com.bytedance.sdk.component.e.a.f;

import android.content.Context;
import com.bytedance.sdk.component.e.a.f.b;
import com.bytedance.sdk.component.e.a.f.c;
import com.bytedance.sdk.component.e.a.f.e;
import com.bytedance.sdk.component.e.a.f.f;
import com.bytedance.sdk.component.e.a.i;

public class a {
    private static volatile b a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b a() {
        if (a != null) return a;
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (a != null) return a;
            a = new c(i.e().d(), new f(i.e().d()));
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }
}

