/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.ad.g
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.t
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.ref.WeakReference
 */
package com.applovin.impl.sdk;

import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.ad.g;
import com.applovin.impl.sdk.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.t;
import java.lang.ref.WeakReference;

public class c {
    private final o a;
    private final WeakReference<g> b;
    private final WeakReference<b.a> c;
    private t d;

    private c(g g2, b.a a2, o o2) {
        this.b = new WeakReference((Object)g2);
        this.c = new WeakReference((Object)a2);
        this.a = o2;
    }

    public static c a(g g2, b.a a2, o o2) {
        c c2 = new c(g2, a2, o2);
        c2.a(g2.U());
        return c2;
    }

    public g a() {
        return (g)this.b.get();
    }

    public void a(long l2) {
        this.b();
        if (!((Boolean)this.a.a(com.applovin.impl.sdk.c.b.bK)).booleanValue() && this.a.U().isApplicationPaused()) {
            return;
        }
        this.d = t.a((long)l2, (o)this.a, (Runnable)new Runnable(){

            public void run() {
                c.this.c();
                c.this.a.R().a(c.this);
            }
        });
    }

    public void b() {
        t t2 = this.d;
        if (t2 != null) {
            t2.d();
            this.d = null;
        }
    }

    public void c() {
        this.b();
        g g2 = this.a();
        if (g2 == null) {
            return;
        }
        g2.V();
        b.a a2 = (b.a)this.c.get();
        if (a2 == null) {
            return;
        }
        a2.onAdExpired(g2);
    }

}

