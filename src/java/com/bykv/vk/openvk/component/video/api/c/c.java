/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.api.c
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  org.json.JSONObject
 */
package com.bykv.vk.openvk.component.video.api.c;

import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.c.b;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

public class c
implements Serializable {
    public String a;
    public int b;
    public final HashMap<String, Object> c = new HashMap();
    public int d;
    private b e;
    private b f;
    private String g;
    private int h = 204800;
    private int i = 0;
    private int j = 0;
    private String k;
    private int l;
    private int m;
    private String n;
    private long o;
    private boolean p;
    private boolean q;
    private int r = 0;
    private int s = 0;
    private int t = 10000;
    private int u = 10000;
    private int v = 10000;
    private int w = 0;
    private JSONObject x = new JSONObject();

    public c(String string2, b b2, b b3, int n2, int n3) {
        this.g = string2;
        this.e = b2;
        this.f = b3;
        this.r = n2;
        this.s = n3;
    }

    public int a() {
        return this.x.optInt("pitaya_cache_size", 0);
    }

    public void a(int n2) {
        this.l = n2;
    }

    public void a(long l2) {
        this.o = l2;
    }

    public void a(String string2) {
        this.g = string2;
    }

    public void a(String string2, Object object) {
        c c2 = this;
        synchronized (c2) {
            this.c.put((Object)string2, object);
            return;
        }
    }

    public void a(boolean bl) {
        this.p = bl;
    }

    public String b() {
        return this.g;
    }

    public void b(int n2) {
        this.m = n2;
    }

    public void b(String string2) {
        this.k = string2;
    }

    public int c() {
        if (this.k()) {
            return this.f.o();
        }
        b b2 = this.e;
        if (b2 != null) {
            return b2.o();
        }
        return 0;
    }

    public void c(int n2) {
        this.b = n2;
    }

    public void c(String string2) {
        this.n = string2;
    }

    public void d(int n2) {
        this.t = n2;
    }

    public void d(String string2) {
        this.a = string2;
    }

    public boolean d() {
        return this.q;
    }

    public int e() {
        return this.l;
    }

    public Object e(String string2) {
        c c2 = this;
        synchronized (c2) {
            Object object = this.c.get((Object)string2);
            return object;
        }
    }

    public void e(int n2) {
        this.u = n2;
    }

    public int f() {
        return this.m;
    }

    public void f(int n2) {
        this.v = n2;
    }

    public long g() {
        return this.o;
    }

    public void g(int n2) {
        this.w = n2;
    }

    public boolean h() {
        return this.p;
    }

    public long i() {
        if (this.k()) {
            return this.f.e();
        }
        b b2 = this.e;
        if (b2 != null) {
            return b2.e();
        }
        return 0L;
    }

    public boolean j() {
        if (this.k()) {
            return this.f.v();
        }
        b b2 = this.e;
        if (b2 != null) {
            return b2.v();
        }
        return true;
    }

    public boolean k() {
        b b2;
        return this.s == 1 && (b2 = this.f) != null && !TextUtils.isEmpty((CharSequence)b2.k()) && (com.bykv.vk.openvk.component.video.api.c.f() == 2 ? Build.VERSION.SDK_INT >= 26 : this.r == 1);
    }

    public float l() {
        if (this.k()) {
            return this.f.h();
        }
        b b2 = this.e;
        if (b2 != null) {
            return b2.h();
        }
        return -1.0f;
    }

    public String m() {
        if (this.k()) {
            return this.f.k();
        }
        b b2 = this.e;
        if (b2 != null) {
            return b2.k();
        }
        return null;
    }

    public String n() {
        if (this.k()) {
            return this.f.n();
        }
        b b2 = this.e;
        if (b2 != null) {
            return b2.n();
        }
        return null;
    }

    public int o() {
        return this.r;
    }

    public int p() {
        return this.t;
    }

    public int q() {
        return this.u;
    }

    public int r() {
        return this.v;
    }

    public int s() {
        return this.w;
    }

    public b t() {
        return this.e;
    }

    public b u() {
        return this.f;
    }
}

