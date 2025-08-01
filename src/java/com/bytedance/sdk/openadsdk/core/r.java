/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.g.a;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.concurrent.ConcurrentHashMap;

public class r {
    public static ConcurrentHashMap<Integer, r> a = new ConcurrentHashMap();
    private String b = "";
    private String c = "";
    private int d;
    private int e;
    private String f;

    public static void b(q q2) {
        if (q2 != null) {
            String string;
            if (TextUtils.isEmpty((CharSequence)q2.ac())) {
                return;
            }
            Integer n2 = q2.aZ();
            if (n2 == 0) {
                return;
            }
            if (a == null) {
                a = new ConcurrentHashMap();
            }
            boolean bl = a.containsKey((Object)n2);
            r r2 = null;
            if (bl) {
                r2 = (r)a.get((Object)n2);
            }
            if (r2 == null) {
                r2 = new r();
            }
            if (TextUtils.isEmpty((CharSequence)(string = q2.bc())) || !string.equals((Object)r2.a())) {
                r2.f();
                r2.a(q2);
                a.put((Object)n2, (Object)r2);
            }
        }
    }

    public static void c(int n2) {
        r r2;
        if (n2 == 0) {
            return;
        }
        if (a == null) {
            a = new ConcurrentHashMap();
        }
        if (a.containsKey((Object)n2) && (r2 = (r)a.get((Object)n2)) != null) {
            r2.b(1);
        }
    }

    public static void c(q q2) {
        r r2;
        if (q2 == null) {
            return;
        }
        Integer n2 = q2.aZ();
        if (n2 == 0) {
            return;
        }
        if (a == null) {
            a = new ConcurrentHashMap();
        }
        if (a.containsKey((Object)n2) && (r2 = (r)a.get((Object)n2)) != null) {
            r2.a(1);
        }
    }

    private void f() {
        this.b = "";
        this.c = "";
        this.d = 0;
        this.e = 0;
    }

    public String a() {
        return this.f;
    }

    public void a(int n2) {
        this.d = n2;
    }

    public void a(q q2) {
        if (q2 != null) {
            String string;
            String[] arrstring;
            String string2 = q2.bc();
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                this.f = string2;
            }
            if (TextUtils.isEmpty((CharSequence)(string = q2.P())) && q2.at()) {
                string = q2.au().i();
            }
            if (!TextUtils.isEmpty((CharSequence)string) && (arrstring = string.split("/")).length >= 3) {
                this.b = arrstring[2];
            }
            if (q2.aa() != null && !TextUtils.isEmpty((CharSequence)q2.aa().c())) {
                this.c = q2.aa().c();
            }
        }
    }

    public String b() {
        return this.b;
    }

    public void b(int n2) {
        this.e = n2;
    }

    public String c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public int e() {
        return this.e;
    }
}

