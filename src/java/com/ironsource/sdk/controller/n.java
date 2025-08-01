/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  com.ironsource.sdk.controller.r
 *  com.ironsource.sdk.g.c
 *  com.ironsource.sdk.j.a.b
 *  com.ironsource.sdk.j.a.c
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.sdk.controller.h;
import com.ironsource.sdk.controller.r;
import com.ironsource.sdk.g.d;
import com.ironsource.sdk.j.a.c;
import com.ironsource.sdk.j.e;
import java.util.Map;
import org.json.JSONObject;

public interface n {
    public void a(Activity var1);

    public void a(Context var1);

    public void a(h.b var1, a var2);

    public void a(com.ironsource.sdk.g.c var1);

    public void a(com.ironsource.sdk.g.c var1, Map<String, String> var2, com.ironsource.sdk.j.a.b var3);

    public void a(com.ironsource.sdk.g.c var1, Map<String, String> var2, c var3);

    public void a(String var1, String var2, com.ironsource.sdk.g.c var3, com.ironsource.sdk.j.a.b var4);

    public void a(String var1, String var2, com.ironsource.sdk.g.c var3, c var4);

    public void a(String var1, String var2, e var3);

    public void a(String var1, String var2, Map<String, String> var3, e var4);

    public void a(Map<String, String> var1, e var2);

    public void a(JSONObject var1);

    public void b(Context var1);

    public void b(com.ironsource.sdk.g.c var1, Map<String, String> var2, c var3);

    public void b(JSONObject var1);

    public d.c c();

    public void d();

    public void destroy();

    public void e();

    @Deprecated
    public void f();

    public void g();

    public static interface a {
        public void onReceive(h.a var1);
    }

    public static interface b {
        public void onReceive(r var1);
    }

}

