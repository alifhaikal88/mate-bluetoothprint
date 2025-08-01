/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.List
 */
package com.bytedance.sdk.component.e.a;

import android.content.Context;
import com.bytedance.sdk.component.e.a.a.e;
import com.bytedance.sdk.component.e.a.b.c;
import com.bytedance.sdk.component.e.a.b.d;
import com.bytedance.sdk.component.e.a.d.a;
import com.bytedance.sdk.component.e.a.e.b;
import com.bytedance.sdk.component.e.a.f;
import java.util.List;

public class i {
    private static volatile com.bytedance.sdk.component.e.a.e.a i;
    private static i k;
    private volatile Context a;
    private volatile com.bytedance.sdk.component.e.a.d.b.a b;
    private volatile com.bytedance.sdk.component.e.a.d.b.a c;
    private volatile com.bytedance.sdk.component.e.a.d.b.a d;
    private volatile com.bytedance.sdk.component.e.a.d.b.a e;
    private volatile e f;
    private volatile boolean g;
    private volatile f h;
    private volatile c j;

    private i() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static com.bytedance.sdk.component.e.a.e.a c() {
        if (i != null) return i;
        Class<i> class_ = i.class;
        synchronized (i.class) {
            if (i != null) return i;
            i = new b();
            // ** MonitorExit[var1] (shouldn't be in output)
            return i;
        }
    }

    public static i e() {
        Class<i> class_ = i.class;
        synchronized (i.class) {
            if (k == null) {
                k = new i();
            }
            i i2 = k;
            // ** MonitorExit[var2] (shouldn't be in output)
            return i2;
        }
    }

    public void a(Context context) {
        this.a = context;
    }

    public void a(e e2) {
        this.f = e2;
    }

    public void a(c c2) {
        this.j = c2;
    }

    public void a(a a2) {
        if (a2 == null) {
            return;
        }
        a2.a(System.currentTimeMillis());
        d.a.a(a2, a2.d());
    }

    public void a(com.bytedance.sdk.component.e.a.d.b.a a2) {
        this.b = a2;
    }

    public void a(f f2) {
        this.h = f2;
    }

    public void a(String string) {
        com.bytedance.sdk.component.e.a.f.a.a().a(string);
    }

    public void a(String string, List<String> list, boolean bl) {
        com.bytedance.sdk.component.e.a.f.a.a().a(string, list, bl);
    }

    public void a(boolean bl) {
        this.g = bl;
    }

    public boolean a() {
        return this.g;
    }

    public e b() {
        return this.f;
    }

    public void b(com.bytedance.sdk.component.e.a.d.b.a a2) {
        this.c = a2;
    }

    public void c(com.bytedance.sdk.component.e.a.d.b.a a2) {
        this.d = a2;
    }

    public Context d() {
        return this.a;
    }

    public void d(com.bytedance.sdk.component.e.a.d.b.a a2) {
        this.e = a2;
    }

    public c f() {
        return this.j;
    }

    public void g() {
        d.a.b();
    }

    public void h() {
        d.a.c();
    }

    public com.bytedance.sdk.component.e.a.d.b.a i() {
        return this.b;
    }

    public com.bytedance.sdk.component.e.a.d.b.a j() {
        return this.c;
    }

    public com.bytedance.sdk.component.e.a.d.b.a k() {
        return this.d;
    }

    public com.bytedance.sdk.component.e.a.d.b.a l() {
        return this.e;
    }

    public f m() {
        return this.h;
    }
}

