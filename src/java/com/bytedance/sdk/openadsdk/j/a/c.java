/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.b.a.m
 *  com.bytedance.sdk.component.b.a.m$a
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.j.b
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.j.a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.j.b;
import com.bytedance.sdk.openadsdk.utils.ac;
import org.json.JSONObject;

public class c {
    public static String a = "response is null";
    public static int b = -10;
    private String c;
    private long d;
    private long e;
    private long f;
    private int g;
    private int h;
    private boolean i = false;
    private String j;
    private int k;

    public c a(int n2) {
        this.k = n2;
        return this;
    }

    public c a(m m2) {
        if (m2 != null) {
            if (m2.f == m.a.a && !TextUtils.isEmpty((CharSequence)m2.a())) {
                this.g = m2.a().getBytes().length;
            }
            if (m2.f == m.a.b && m2.e != null) {
                this.g = m2.e.length;
            }
        }
        return this;
    }

    public c a(String string) {
        this.c = string;
        return this;
    }

    public c a(boolean bl) {
        this.i = bl;
        return this;
    }

    public void a() {
        this.d = SystemClock.elapsedRealtime();
    }

    public c b(String string) {
        byte[] arrby;
        if (!TextUtils.isEmpty((CharSequence)string) && (arrby = string.getBytes()) != null) {
            this.g = arrby.length;
        }
        return this;
    }

    public void b() {
        this.f = SystemClock.elapsedRealtime() - this.d;
    }

    public c c(String string) {
        byte[] arrby;
        if (!TextUtils.isEmpty((CharSequence)string) && (arrby = string.getBytes()) != null) {
            this.h = arrby.length;
        }
        return this;
    }

    public void c() {
        this.e = SystemClock.elapsedRealtime() - this.d;
        b.a((c)this);
    }

    public c d(String string) {
        this.j = string;
        return this;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", (Object)this.c);
            jSONObject.put("duration", this.e);
            jSONObject.put("request_size", this.g);
            jSONObject.put("response_size", this.h);
            int n2 = this.i ? 1 : 0;
            jSONObject.put("result", n2);
            if (!this.i && !TextUtils.isEmpty((CharSequence)this.j)) {
                jSONObject.put("msg", (Object)this.j);
            }
            jSONObject.put("conn_type", ac.m(o.a()));
            jSONObject.put("timezone", (Object)ac.r());
            long l2 = this.f;
            if (l2 > 0L) {
                jSONObject.put("net_duration", l2);
            }
            jSONObject.put("code", this.k);
            return jSONObject.toString();
        }
        catch (Exception exception) {}
        return jSONObject.toString();
    }
}

