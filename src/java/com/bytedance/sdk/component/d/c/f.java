/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.ExecutorService
 */
package com.bytedance.sdk.component.d.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.d.c;
import com.bytedance.sdk.component.d.c.a.a;
import com.bytedance.sdk.component.d.c.a.a.b;
import com.bytedance.sdk.component.d.c.a.b.e;
import com.bytedance.sdk.component.d.c.g;
import com.bytedance.sdk.component.d.c.h;
import com.bytedance.sdk.component.d.d;
import com.bytedance.sdk.component.d.l;
import com.bytedance.sdk.component.d.m;
import com.bytedance.sdk.component.d.p;
import com.bytedance.sdk.component.d.q;
import com.bytedance.sdk.component.d.r;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

public class f {
    private Map<String, List<com.bytedance.sdk.component.d.c.c>> a = new ConcurrentHashMap();
    private final m b;
    private Map<String, q> c = new HashMap();
    private Map<String, r> d = new HashMap();
    private Map<String, c> e = new HashMap();
    private d f;
    private l g;
    private ExecutorService h;
    private p i;

    public f(Context context, m m2) {
        this.b = h.a(m2);
        a.a(context, m2.h());
    }

    private q d(com.bytedance.sdk.component.d.b b2) {
        q q2 = this.b.d();
        if (q2 != null) {
            return com.bytedance.sdk.component.d.c.a.b.a.a(q2);
        }
        return com.bytedance.sdk.component.d.c.a.b.a.a(b2.b());
    }

    private r e(com.bytedance.sdk.component.d.b b2) {
        r r2 = this.b.e();
        if (r2 != null) {
            return r2;
        }
        return e.a(b2.b());
    }

    private c f(com.bytedance.sdk.component.d.b b2) {
        c c2 = this.b.f();
        if (c2 != null) {
            return c2;
        }
        return new b(b2.e(), b2.a(), this.e());
    }

    private d h() {
        d d2 = this.b.c();
        if (d2 == null) {
            d2 = com.bytedance.sdk.component.d.b.b.a();
        }
        return d2;
    }

    private l i() {
        l l2 = this.b.a();
        if (l2 != null) {
            return l2;
        }
        return com.bytedance.sdk.component.d.a.b.a();
    }

    private ExecutorService j() {
        ExecutorService executorService = this.b.b();
        if (executorService != null) {
            return executorService;
        }
        return com.bytedance.sdk.component.d.a.c.a();
    }

    private p k() {
        p p2 = this.b.g();
        if (p2 == null) {
            p2 = new g();
        }
        return p2;
    }

    public com.bytedance.sdk.component.d.c.b.a a(com.bytedance.sdk.component.d.c.c c2) {
        ImageView.ScaleType scaleType = c2.d();
        if (scaleType == null) {
            scaleType = com.bytedance.sdk.component.d.c.b.a.a;
        }
        ImageView.ScaleType scaleType2 = scaleType;
        Bitmap.Config config = c2.j();
        if (config == null) {
            config = com.bytedance.sdk.component.d.c.b.a.b;
        }
        Bitmap.Config config2 = config;
        com.bytedance.sdk.component.d.c.b.a a2 = new com.bytedance.sdk.component.d.c.b.a(c2.b(), c2.c(), scaleType2, config2, c2.f(), c2.g());
        return a2;
    }

    public c a(String string) {
        return this.c(a.a(new File(string)));
    }

    public q a(com.bytedance.sdk.component.d.b b2) {
        String string;
        q q2;
        if (b2 == null) {
            b2 = a.f();
        }
        if ((q2 = (q)this.c.get((Object)(string = b2.e().toString()))) == null) {
            q2 = this.d(b2);
            this.c.put((Object)string, (Object)q2);
        }
        return q2;
    }

    public Collection<r> a() {
        return this.d.values();
    }

    public r b(com.bytedance.sdk.component.d.b b2) {
        String string;
        r r2;
        if (b2 == null) {
            b2 = a.f();
        }
        if ((r2 = (r)this.d.get((Object)(string = b2.e().toString()))) == null) {
            r2 = this.e(b2);
            this.d.put((Object)string, (Object)r2);
        }
        return r2;
    }

    public Collection<c> b() {
        return this.e.values();
    }

    public c c(com.bytedance.sdk.component.d.b b2) {
        String string;
        c c2;
        if (b2 == null) {
            b2 = a.f();
        }
        if ((c2 = (c)this.e.get((Object)(string = b2.e().toString()))) == null) {
            c2 = this.f(b2);
            this.e.put((Object)string, (Object)c2);
        }
        return c2;
    }

    public d c() {
        if (this.f == null) {
            this.f = this.h();
        }
        return this.f;
    }

    public l d() {
        if (this.g == null) {
            this.g = this.i();
        }
        return this.g;
    }

    public ExecutorService e() {
        if (this.h == null) {
            this.h = this.j();
        }
        return this.h;
    }

    public Map<String, List<com.bytedance.sdk.component.d.c.c>> f() {
        return this.a;
    }

    public p g() {
        if (this.i == null) {
            this.i = this.k();
        }
        return this.i;
    }
}

