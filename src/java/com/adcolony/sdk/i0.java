/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.adcolony.sdk.AdColonyAppOptions
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.j0
 *  com.adcolony.sdk.k
 *  com.adcolony.sdk.k0
 *  com.adcolony.sdk.v0
 *  com.adcolony.sdk.z0
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.RejectedExecutionException
 *  java.util.concurrent.ScheduledExecutorService
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONException
 */
package com.adcolony.sdk;

import android.content.Context;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAppOptions;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.k0;
import com.adcolony.sdk.l;
import com.adcolony.sdk.v0;
import com.adcolony.sdk.z0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

class i0 {
    private final LinkedHashMap<Integer, k0> a = new LinkedHashMap();
    private int b = 2;
    private final HashMap<String, ArrayList<j0>> c = new HashMap();
    private int d = 1;
    private final LinkedBlockingQueue<f1> e = new LinkedBlockingQueue();
    private boolean f = false;
    private final ScheduledExecutorService g = Executors.newSingleThreadScheduledExecutor();
    private final ExecutorService h = Executors.newSingleThreadExecutor();
    private ScheduledFuture<?> i;

    i0() {
    }

    static /* synthetic */ int a(i0 i02) {
        int n2 = i02.d;
        i02.d = n2 + 1;
        return n2;
    }

    private void a(f1 f12) {
        this.b();
        this.e.add((Object)f12);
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
    private void a(String string2, f1 f12) {
        HashMap<String, ArrayList<j0>> hashMap;
        HashMap<String, ArrayList<j0>> hashMap2 = hashMap = this.c;
        // MONITORENTER : hashMap2
        ArrayList arrayList = (ArrayList)this.c.get((Object)string2);
        if (arrayList == null) {
            // MONITOREXIT : hashMap2
            return;
        }
        ArrayList arrayList2 = new ArrayList((Collection)arrayList);
        // MONITOREXIT : hashMap2
        h0 h02 = new h0(f12);
        Iterator iterator = arrayList2.iterator();
        while (iterator.hasNext()) {
            j0 j02 = (j0)iterator.next();
            try {
                j02.a(h02);
            }
            catch (RuntimeException runtimeException) {
                new e0.a().a((Object)runtimeException).a(e0.i);
                runtimeException.printStackTrace();
                return;
            }
        }
        return;
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : hashMap2
                throw throwable;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b() {
        LinkedBlockingQueue<f1> linkedBlockingQueue;
        if (this.f) {
            return;
        }
        LinkedBlockingQueue<f1> linkedBlockingQueue2 = linkedBlockingQueue = this.e;
        synchronized (linkedBlockingQueue2) {
            if (this.f) {
                return;
            }
            this.f = true;
        }
        new Thread(new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Converted monitor instructions to comments
             * Lifted jumps to return sites
             */
            public void run() {
                do {
                    try {
                        f1 f12;
                        LinkedBlockingQueue linkedBlockingQueue;
                        while ((f12 = (f1)i0.this.e.poll(60L, TimeUnit.SECONDS)) != null) {
                            i0.this.b(f12);
                        }
                        LinkedBlockingQueue linkedBlockingQueue2 = linkedBlockingQueue = i0.this.e;
                        // MONITORENTER : linkedBlockingQueue2
                    }
                    catch (InterruptedException interruptedException) {
                        new e0.a().a("Native messages thread was interrupted: ").a(interruptedException.toString()).a(e0.i);
                        continue;
                    }
                    if (i0.this.e.peek() == null) {
                        i0.this.f = false;
                        // MONITOREXIT : linkedBlockingQueue2
                        return;
                    }
                    // MONITOREXIT : linkedBlockingQueue2
                    continue;
                    break;
                } while (true);
            }
        }).start();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(final f1 f12) {
        try {
            final String string2 = f12.e("m_type");
            int n2 = f12.b("m_origin");
            Runnable runnable = new Runnable(){

                public void run() {
                    i0.this.a(string2, f12);
                }
            };
            if (n2 >= 2) {
                z0.b((Runnable)runnable);
                return;
            }
            this.h.execute(runnable);
            return;
        }
        catch (JSONException jSONException) {
            new e0.a().a("JSON error from message dispatcher's dispatchNativeMessage(): ").a(jSONException.toString()).a(e0.i);
            return;
        }
        catch (RejectedExecutionException rejectedExecutionException) {
            new e0.a().a("RejectedExecutionException from message dispatcher's dispatchNativeMessage(): ").a(rejectedExecutionException.toString()).a(e0.i);
            return;
        }
    }

    private void g() {
        if (this.i == null) {
            try {
                this.i = this.g.scheduleAtFixedRate(new Runnable(){

                    public void run() {
                        com.adcolony.sdk.a.f();
                        if (!i0.this.f()) {
                            i0.this.i();
                        }
                    }
                }, 0L, 17L, TimeUnit.MILLISECONDS);
                return;
            }
            catch (RejectedExecutionException rejectedExecutionException) {
                new e0.a().a("Error when scheduling message pumping").a(rejectedExecutionException.toString()).a(e0.i);
            }
        }
    }

    k0 a(int n2) {
        return (k0)this.a.get((Object)n2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    k0 a(k0 k02) {
        LinkedHashMap<Integer, k0> linkedHashMap;
        LinkedHashMap<Integer, k0> linkedHashMap2 = linkedHashMap = this.a;
        synchronized (linkedHashMap2) {
            this.a.put((Object)k02.getAdcModuleId(), (Object)k02);
            this.h();
            return k02;
        }
    }

    void a() {
        k k2 = com.adcolony.sdk.a.b();
        if (!k2.E() && !k2.F()) {
            final Context context = com.adcolony.sdk.a.a();
            if (context == null) {
                return;
            }
            this.b();
            z0.b((Runnable)new Runnable(){

                public void run() {
                    f1 f12 = com.adcolony.sdk.a.b().u().b();
                    f1 f13 = c0.b();
                    c0.a((f1)f12, (String)"os_name", (String)"android");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(com.adcolony.sdk.a.b().z().a());
                    stringBuilder.append("7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5");
                    c0.a((f1)f13, (String)"filepath", (String)stringBuilder.toString());
                    c0.a((f1)f13, (String)"info", (f1)f12);
                    c0.b((f1)f13, (String)"m_origin", (int)0);
                    c0.b((f1)f13, (String)"m_id", (int)i0.a(i0.this));
                    c0.a((f1)f13, (String)"m_type", (String)"Controller.create");
                    h0 h02 = new h0(f13);
                    try {
                        l.b(context, h02);
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        e0.a a2 = new e0.a();
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(runtimeException.toString());
                        stringBuilder2.append(": during WebView initialization.");
                        a2.a(stringBuilder2.toString()).a(" Disabling AdColony.").a(e0.h);
                        AdColony.disable();
                        return;
                    }
                }
            });
        }
    }

    void a(String string2, j0 j02) {
        ArrayList arrayList = (ArrayList)this.c.get((Object)string2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c.put((Object)string2, (Object)arrayList);
        }
        arrayList.add((Object)j02);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void b(String string2, j0 j02) {
        HashMap<String, ArrayList<j0>> hashMap;
        HashMap<String, ArrayList<j0>> hashMap2 = hashMap = this.c;
        synchronized (hashMap2) {
            ArrayList arrayList = (ArrayList)this.c.get((Object)string2);
            if (arrayList != null) {
                arrayList.remove((Object)j02);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    boolean b(int n2) {
        LinkedHashMap<Integer, k0> linkedHashMap;
        LinkedHashMap<Integer, k0> linkedHashMap2 = linkedHashMap = this.a;
        synchronized (linkedHashMap2) {
            k0 k02 = (k0)this.a.remove((Object)n2);
            if (k02 != null) {
                k02.c();
                return true;
            }
            return false;
        }
    }

    boolean b(k0 k02) {
        return this.b(k02.getAdcModuleId());
    }

    l c() {
        k0 k02 = this.a(1);
        if (k02 instanceof l) {
            return (l)k02;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void c(f1 f12) {
        try {
            if (f12.c("m_id", this.d)) {
                this.d = 1 + this.d;
            }
            f12.c("m_origin", 0);
            int n2 = f12.b("m_target");
            if (n2 == 0) {
                this.a(f12);
                return;
            }
            k0 k02 = (k0)this.a.get((Object)n2);
            if (k02 == null) return;
            k02.a(f12);
            return;
        }
        catch (JSONException jSONException) {
            new e0.a().a("JSON error in ADCMessageDispatcher's sendMessage(): ").a(jSONException.toString()).a(e0.i);
        }
    }

    LinkedHashMap<Integer, k0> d() {
        return this.a;
    }

    int e() {
        int n2 = this.b;
        this.b = n2 + 1;
        return n2;
    }

    boolean f() {
        Iterator iterator = this.a.values().iterator();
        while (iterator.hasNext()) {
            if (!((k0)iterator.next()).a()) continue;
            return true;
        }
        return false;
    }

    void h() {
        if (this.f()) {
            this.g();
        }
    }

    void i() {
        ScheduledFuture<?> scheduledFuture = this.i;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isCancelled()) {
                this.i.cancel(false);
            }
            this.i = null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void j() {
        LinkedHashMap<Integer, k0> linkedHashMap;
        LinkedHashMap<Integer, k0> linkedHashMap2 = linkedHashMap = this.a;
        synchronized (linkedHashMap2) {
            ArrayList arrayList = new ArrayList(this.a.values());
            Collections.reverse((List)arrayList);
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                ((k0)iterator.next()).b();
            }
            return;
        }
    }

}

