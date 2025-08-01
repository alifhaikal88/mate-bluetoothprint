/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  com.bytedance.sdk.openadsdk.core.p
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.dislike;

import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import java.util.List;

public class a {
    private static volatile a a;
    private final p<com.bytedance.sdk.openadsdk.b.a> b = o.c();

    private a() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a a() {
        if (a != null) return a;
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (a != null) return a;
            a = new a();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    public void a(String string, List<FilterWord> list) {
        this.a(string, list, null, null);
    }

    public void a(String string, List<FilterWord> list, String string2, String string3) {
        this.b.a(string, list, string2, string3);
    }
}

