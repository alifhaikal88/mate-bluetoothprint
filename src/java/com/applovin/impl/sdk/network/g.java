/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.network.PostbackServiceImpl
 *  com.applovin.impl.sdk.network.j
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinPostbackListener
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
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

import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.network.i;
import com.applovin.impl.sdk.network.j;
import com.applovin.impl.sdk.network.k;
import com.applovin.impl.sdk.network.l;
import com.applovin.impl.sdk.o;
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

public class g
implements AppLovinBroadcastManager.Receiver,
k {
    private final o a;
    private final y b;
    private final int c;
    private final i d;
    private final Object e = new Object();
    private final List<j> f;
    private final Set<j> g = new HashSet();
    private final List<j> h = new ArrayList();

    public g(o o2) {
        if (o2 != null) {
            int n2;
            this.a = o2;
            this.b = o2.F();
            this.c = n2 = ((Integer)o2.a(b.do)).intValue();
            if (((Boolean)o2.a(b.ds)).booleanValue()) {
                i i2;
                this.d = i2 = new i(this, o2);
                this.f = i2.a(n2);
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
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
            stringBuilder.append("Preparing to submit postback: ");
            stringBuilder.append((Object)j2);
            y2.b("PersistentPostbackManagerV2", stringBuilder.toString());
        }
        if (this.a.c() && !j2.q()) {
            if (y.a()) {
                this.b.b("PersistentPostbackManagerV2", "Skipping postback dispatch because SDK is still initializing - postback will be dispatched afterwards");
            }
            return;
        }
        if (TextUtils.isEmpty((CharSequence)j2.b())) {
            if (y.a()) {
                this.b.e("PersistentPostbackManagerV2", "Skipping empty postback dispatch...");
            }
            return;
        }
        Object object3 = object = this.e;
        synchronized (object3) {
            if (this.g.contains((Object)j2)) {
                if (y.a()) {
                    y y3 = this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Skipping in progress postback: ");
                    stringBuilder.append(j2.b());
                    y3.b("PersistentPostbackManagerV2", stringBuilder.toString());
                }
                return;
            }
            j2.m();
        }
        Integer n2 = (Integer)this.a.a(b.dm);
        if (j2.l() > n2) {
            if (y.a()) {
                y y4 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Exceeded maximum persisted attempt count of ");
                stringBuilder.append((Object)n2);
                stringBuilder.append(". Dequeuing postback: ");
                stringBuilder.append((Object)j2);
                y4.d("PersistentPostbackManagerV2", stringBuilder.toString());
            }
            this.d(j2);
            return;
        }
        Object object4 = object2 = this.e;
        synchronized (object4) {
            this.g.add((Object)j2);
        }
        JSONObject jSONObject = j2.f() != null ? new JSONObject(j2.f()) : null;
        l l2 = l.b(this.a).d(j2.b()).e(j2.c()).c((Map<String, String>)j2.d()).f(j2.a()).d((Map<String, String>)j2.e()).b(jSONObject).h(j2.i()).g(j2.h()).b(j2.g()).i(j2.j()).g(j2.k()).b();
        if (y.a()) {
            y y5 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Submitting postback: ");
            stringBuilder.append((Object)j2);
            y5.b("PersistentPostbackManagerV2", stringBuilder.toString());
        }
        this.a.ah().dispatchPostbackRequest(l2, new AppLovinPostbackListener(){

            public void onPostbackFailure(String string, int n2) {
                g.this.b;
                if (y.a()) {
                    y y2 = g.this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to submit postback: ");
                    stringBuilder.append((Object)j2);
                    stringBuilder.append(" with error code: ");
                    stringBuilder.append(n2);
                    stringBuilder.append("; will retry later...");
                    y2.c("PersistentPostbackManagerV2", stringBuilder.toString());
                }
                g.this.e(j2);
                com.applovin.impl.sdk.utils.o.a(appLovinPostbackListener, string, n2);
            }

            public void onPostbackSuccess(String string) {
                g.this.d(j2);
                g.this.b;
                if (y.a()) {
                    y y2 = g.this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Successfully submit postback: ");
                    stringBuilder.append((Object)j2);
                    y2.b("PersistentPostbackManagerV2", stringBuilder.toString());
                }
                g.this.b();
                com.applovin.impl.sdk.utils.o.a(appLovinPostbackListener, string);
            }
        });
    }

    private void a(Runnable runnable, boolean bl, boolean bl2) {
        if (bl) {
            ac ac2 = new ac(this.a, bl2, "runPostbackTask", runnable);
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
    private void b() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            Iterator iterator = this.h.iterator();
            do {
                if (!iterator.hasNext()) {
                    this.h.clear();
                    return;
                }
                this.b((j)iterator.next());
            } while (true);
        }
    }

    private void b(j j2) {
        this.a(j2, null);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void c(j j2) {
        Object object;
        Object object2 = object = this.e;
        // MONITORENTER : object2
        while (this.f.size() > this.c) {
            this.f.remove(0);
        }
        this.f.add((Object)j2);
        // MONITOREXIT : object2
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : object2
                throw throwable;
            }
        }
        if (!y.a()) return;
        y y2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Enqueued postback: ");
        stringBuilder.append((Object)j2);
        y2.b("PersistentPostbackManagerV2", stringBuilder.toString());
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
        this.g.remove((Object)j2);
        this.f.remove((Object)j2);
        // MONITOREXIT : object2
        if (!y.a()) return;
        y y2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Dequeued postback: ");
        stringBuilder.append((Object)j2);
        y2.b("PersistentPostbackManagerV2", stringBuilder.toString());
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
            this.g.remove((Object)j2);
            this.h.add((Object)j2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected List<j> a() {
        Object object;
        ArrayList arrayList = new ArrayList();
        Object object2 = object = this.e;
        synchronized (object2) {
            if (((Boolean)this.a.a(b.dr)).booleanValue()) {
                arrayList.ensureCapacity(this.h.size());
                arrayList.addAll(this.h);
            } else {
                arrayList.ensureCapacity(this.f.size());
                arrayList.addAll(this.f);
            }
            return arrayList;
        }
    }

    @Override
    public void a(j j2) {
        this.a(j2, true);
    }

    @Override
    public void a(j j2, boolean bl) {
        this.a(j2, bl, null);
    }

    public void a(final j j2, boolean bl, final AppLovinPostbackListener appLovinPostbackListener) {
        if (TextUtils.isEmpty((CharSequence)j2.b())) {
            if (y.a()) {
                this.b.e("PersistentPostbackManagerV2", "Requested a postback dispatch for empty URL; nothing to do...");
            }
            return;
        }
        if (bl) {
            j2.n();
        }
        this.a(new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                Object object;
                Object object2 = object = g.this.e;
                synchronized (object2) {
                    g.this.c(j2);
                    g.this.a(j2, appLovinPostbackListener);
                    return;
                }
            }
        }, w.b(), j2.q());
    }

    @Override
    public void c() {
        this.a(new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                Object object;
                Object object2 = object = g.this.e;
                synchronized (object2) {
                    Iterator iterator = new ArrayList((Collection)g.this.f).iterator();
                    while (iterator.hasNext()) {
                        j j2 = (j)iterator.next();
                        g.this.b(j2);
                    }
                    return;
                }
            }
        }, (boolean)((Boolean)this.a.a(b.dn)), false);
    }

    @Override
    public void onReceive(Intent intent, Map<String, Object> map) {
        this.a.G().a((d)this.d, r.b.e);
    }

}

