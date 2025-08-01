/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.ironsource.mediationsdk.adunit.b;

import android.app.Activity;
import android.text.TextUtils;
import com.ironsource.mediationsdk.adunit.b.b;
import com.ironsource.mediationsdk.adunit.b.d;
import com.ironsource.mediationsdk.adunit.b.f;
import java.util.HashMap;
import java.util.Map;

public final class a
extends f {
    public a(d d2) {
        super(d2);
    }

    public final void a() {
        this.a(b.Q);
    }

    public final void a(Activity activity, String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        if (activity != null) {
            hashMap.put((Object)"ext1", (Object)"init_context_flow");
        }
        this.a(b.n, (Map<String, Object>)hashMap);
    }

    public final void a(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        this.a(b.p, (Map<String, Object>)hashMap);
    }

    public final void a(String string2, int n2, String string3, String string4) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        hashMap.put((Object)"errorCode", (Object)n2);
        hashMap.put((Object)"reason", (Object)string3);
        if (!TextUtils.isEmpty((CharSequence)string4)) {
            hashMap.put((Object)"ext1", (Object)string4);
        }
        this.a(b.q, (Map<String, Object>)hashMap);
    }

    public final void a(String string2, String string3) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            hashMap.put((Object)"ext1", (Object)string3);
        }
        this.a(b.w, (Map<String, Object>)hashMap);
    }

    public final void a(String string2, String string3, int n2, long l2, String string4, long l3, Map<String, Object> map, String string5) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        hashMap.put((Object)"rewardName", (Object)string3);
        hashMap.put((Object)"rewardAmount", (Object)n2);
        hashMap.put((Object)"transId", (Object)string4);
        if (l3 != 0L) {
            hashMap.put((Object)"duration", (Object)l3);
        }
        hashMap.putAll(map);
        if (!TextUtils.isEmpty((CharSequence)string5)) {
            hashMap.put((Object)"dynamicUserId", (Object)string5);
        }
        this.a(b.A, (Map<String, Object>)hashMap, l2);
    }

    public final void a(boolean bl) {
        HashMap hashMap = new HashMap();
        String string2 = bl ? "true" : "false";
        hashMap.put((Object)"status", (Object)string2);
        this.a(b.o, (Map<String, Object>)hashMap);
    }

    public final void b(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        this.a(b.u, (Map<String, Object>)hashMap);
    }

    public final void c(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        this.a(b.v, (Map<String, Object>)hashMap);
    }

    public final void d(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        this.a(b.r, (Map<String, Object>)hashMap);
    }

    public final void e(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        this.a(b.s, (Map<String, Object>)hashMap);
    }

    public final void f(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        this.a(b.t, (Map<String, Object>)hashMap);
    }

    public final void g(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        this.a(b.x, (Map<String, Object>)hashMap);
    }

    public final void h(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        this.a(b.y, (Map<String, Object>)hashMap);
    }

    public final void i(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        this.a(b.z, (Map<String, Object>)hashMap);
    }

    public final void j(String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"placement", (Object)string2);
        this.a(b.P, (Map<String, Object>)hashMap);
    }
}

