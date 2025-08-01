/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.aa
 *  com.applovin.impl.sdk.ad.d
 *  com.applovin.impl.sdk.ad.f
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 */
package com.applovin.impl.sdk;

import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.aa;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import java.util.HashMap;
import java.util.Map;

public class d {
    private final o a;
    private final y b;
    private final Object c;
    private final Map<com.applovin.impl.sdk.ad.d, aa> d;
    private final Map<com.applovin.impl.sdk.ad.d, aa> e;

    d(o o2) {
        this.a = o2;
        this.b = o2.F();
        this.d = new HashMap();
        this.e = new HashMap();
        this.c = new Object();
        for (com.applovin.impl.sdk.ad.d d2 : com.applovin.impl.sdk.ad.d.f()) {
            this.d.put((Object)d2, (Object)new aa());
            this.e.put((Object)d2, (Object)new aa());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private aa d(com.applovin.impl.sdk.ad.d d2) {
        Object object;
        Object object2 = object = this.c;
        synchronized (object2) {
            aa aa2 = (aa)this.d.get((Object)d2);
            if (aa2 == null) {
                aa2 = new aa();
                this.d.put((Object)d2, (Object)aa2);
            }
            return aa2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private aa e(com.applovin.impl.sdk.ad.d d2) {
        Object object;
        Object object2 = object = this.c;
        synchronized (object2) {
            aa aa2 = (aa)this.e.get((Object)d2);
            if (aa2 == null) {
                aa2 = new aa();
                this.e.put((Object)d2, (Object)aa2);
            }
            return aa2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private aa f(com.applovin.impl.sdk.ad.d d2) {
        Object object;
        Object object2 = object = this.c;
        synchronized (object2) {
            aa aa2 = this.e(d2);
            if (aa2.a() <= 0) return this.d(d2);
            return aa2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public AppLovinAdImpl a(com.applovin.impl.sdk.ad.d d2) {
        f f2;
        Object object;
        Object object2 = object = this.c;
        // MONITORENTER : object2
        aa aa2 = this.d(d2);
        if (aa2.a() > 0) {
            this.e(d2).a(aa2.c());
            f2 = new f(d2, this.a);
        } else {
            f2 = null;
        }
        // MONITOREXIT : object2
        if (f2 != null) {
            if (!y.a()) return f2;
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Retrieved ad of zone ");
            stringBuilder.append((Object)d2);
            stringBuilder.append("...");
            y2.b("AdPreloadManager", stringBuilder.toString());
            return f2;
        }
        if (!y.a()) return f2;
        y y3 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unable to retrieve ad of zone ");
        stringBuilder.append((Object)d2);
        stringBuilder.append("...");
        y3.b("AdPreloadManager", stringBuilder.toString());
        return f2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void a(AppLovinAdImpl appLovinAdImpl) {
        Object object;
        Object object2 = object = this.c;
        synchronized (object2) {
            this.d(appLovinAdImpl.getAdZone()).a(appLovinAdImpl);
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Ad enqueued: ");
                stringBuilder.append((Object)appLovinAdImpl);
                y2.b("AdPreloadManager", stringBuilder.toString());
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AppLovinAdImpl b(com.applovin.impl.sdk.ad.d d2) {
        Object object;
        Object object2 = object = this.c;
        synchronized (object2) {
            return this.f(d2).c();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AppLovinAdBase c(com.applovin.impl.sdk.ad.d d2) {
        Object object;
        Object object2 = object = this.c;
        synchronized (object2) {
            return this.f(d2).d();
        }
    }
}

