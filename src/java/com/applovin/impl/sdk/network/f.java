/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.network.PostbackServiceImpl
 *  com.applovin.impl.sdk.network.h
 *  com.applovin.impl.sdk.network.j
 *  com.applovin.impl.sdk.network.k
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinPostbackListener
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.network.h;
import com.applovin.impl.sdk.network.j;
import com.applovin.impl.sdk.network.k;
import com.applovin.impl.sdk.network.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinPostbackListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class f
implements k {
    private final o a;
    private final y b;
    private final int c;
    private final h d;
    private final Object e = new Object();
    private final ArrayList<j> f;
    private final ArrayList<j> g = new ArrayList();
    private long h = 0L;
    private final Set<j> i = new HashSet();

    public f(o o2) {
        if (o2 != null) {
            int n2;
            this.a = o2;
            this.b = o2.F();
            this.c = n2 = ((Integer)o2.a(b.do)).intValue();
            if (((Boolean)o2.a(b.ds)).booleanValue()) {
                h h2;
                this.d = h2 = new h(this, o2);
                this.f = h2.a(n2);
                h2.a();
                return;
            }
            this.d = null;
            this.f = new ArrayList();
            return;
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(final j j2, final AppLovinPostbackListener appLovinPostbackListener) {
        Object object;
        Object object2;
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Preparing to submit postback...");
            stringBuilder.append((Object)j2);
            y2.b("PersistentPostbackManager", stringBuilder.toString());
        }
        if (this.a.c() && !j2.q()) {
            if (y.a()) {
                this.b.b("PersistentPostbackManager", "Skipping postback dispatch because SDK is still initializing - postback will be dispatched afterwards");
            }
            return;
        }
        Object object3 = object = this.e;
        synchronized (object3) {
            if (this.i.contains((Object)j2)) {
                if (y.a()) {
                    y y3 = this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Skip pending postback: ");
                    stringBuilder.append(j2.b());
                    y3.b("PersistentPostbackManager", stringBuilder.toString());
                }
                return;
            }
            j2.m();
            this.d();
        }
        int n2 = (Integer)this.a.a(b.dm);
        if (j2.l() > n2) {
            if (y.a()) {
                y y4 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Exceeded maximum persisted attempt count of ");
                stringBuilder.append(n2);
                stringBuilder.append(". Dequeuing postback: ");
                stringBuilder.append((Object)j2);
                y4.d("PersistentPostbackManager", stringBuilder.toString());
            }
            this.d(j2);
            return;
        }
        Object object4 = object2 = this.e;
        synchronized (object4) {
            this.i.add((Object)j2);
        }
        JSONObject jSONObject = j2.f() != null ? new JSONObject(j2.f()) : null;
        l l2 = l.b(this.a).d(j2.b()).e(j2.c()).c((Map<String, String>)j2.d()).f(j2.a()).d((Map<String, String>)j2.e()).b(jSONObject).h(j2.i()).g(j2.h()).b(j2.g()).i(j2.j()).g(j2.k()).b();
        this.a.ah().dispatchPostbackRequest(l2, new AppLovinPostbackListener(){

            public void onPostbackFailure(String string2, int n2) {
                f.this.b;
                if (y.a()) {
                    y y2 = f.this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to submit postback with errorCode ");
                    stringBuilder.append(n2);
                    stringBuilder.append(". Will retry later...  Postback: ");
                    stringBuilder.append((Object)j2);
                    y2.c("PersistentPostbackManager", stringBuilder.toString());
                }
                f.this.e(j2);
                com.applovin.impl.sdk.utils.o.a(appLovinPostbackListener, string2, n2);
            }

            public void onPostbackSuccess(String string2) {
                f.this.d(j2);
                f.this.b;
                if (y.a()) {
                    y y2 = f.this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Successfully submitted postback: ");
                    stringBuilder.append((Object)j2);
                    y2.b("PersistentPostbackManager", stringBuilder.toString());
                }
                f.this.e();
                com.applovin.impl.sdk.utils.o.a(appLovinPostbackListener, string2);
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(j j2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            do {
                if (this.f.size() <= this.c) {
                    this.f.add((Object)j2);
                    this.d();
                    if (!y.a()) return;
                    y y2 = this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Enqueued postback: ");
                    stringBuilder.append((Object)j2);
                    y2.b("PersistentPostbackManager", stringBuilder.toString());
                    return;
                }
                this.f.remove(0);
            } while (true);
        }
    }

    private void c(j j2) {
        this.a(j2, null);
    }

    private void d() {
        this.h = System.currentTimeMillis();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void d(j j2) {
        Object object;
        Object object2 = object = this.e;
        // MONITORENTER : object2
        this.i.remove((Object)j2);
        this.f.remove((Object)j2);
        this.d();
        // MONITOREXIT : object2
        if (!y.a()) return;
        y y2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Dequeued successfully transmitted postback: ");
        stringBuilder.append((Object)j2);
        y2.b("PersistentPostbackManager", stringBuilder.toString());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            Iterator iterator = this.g.iterator();
            do {
                if (!iterator.hasNext()) {
                    this.g.clear();
                    return;
                }
                this.c((j)iterator.next());
            } while (true);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(j j2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            this.i.remove((Object)j2);
            this.g.add((Object)j2);
            return;
        }
    }

    long a() {
        return this.h;
    }

    public void a(j j2) {
        this.a(j2, true);
    }

    public void a(j j2, boolean bl) {
        this.a(j2, bl, null);
    }

    public void a(final j j2, boolean bl, final AppLovinPostbackListener appLovinPostbackListener) {
        if (!StringUtils.isValidString(j2.b())) {
            return;
        }
        if (bl) {
            j2.n();
        }
        Runnable runnable = new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                Object object;
                Object object2 = object = f.this.e;
                synchronized (object2) {
                    f.this.b(j2);
                    f.this.a(j2, appLovinPostbackListener);
                    return;
                }
            }
        };
        if (w.b()) {
            ac ac2 = new ac(this.a, j2.q(), "submitPostback", runnable);
            this.a.G().a((d)ac2, r.b.e);
            return;
        }
        runnable.run();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    List<j> b() {
        Object object;
        ArrayList arrayList = new ArrayList();
        Object object2 = object = this.e;
        synchronized (object2) {
            arrayList.ensureCapacity(this.f.size());
            arrayList.addAll(this.f);
            return arrayList;
        }
    }

    public void c() {
        Runnable runnable = new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                Object object;
                Object object2 = object = f.this.e;
                synchronized (object2) {
                    if (f.this.f == null) return;
                    Iterator iterator = new ArrayList((Collection)f.this.f).iterator();
                    while (iterator.hasNext()) {
                        j j2 = (j)iterator.next();
                        f.this.c(j2);
                    }
                    return;
                }
            }
        };
        if (((Boolean)this.a.a(b.dn)).booleanValue()) {
            ac ac2 = new ac(this.a, "flushPostbacksQueue", runnable);
            this.a.G().a((d)ac2, r.b.e);
            return;
        }
        runnable.run();
    }

}

