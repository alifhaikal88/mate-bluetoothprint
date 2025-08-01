/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.core.m
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.Executor
 *  java.util.concurrent.Executors
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.bytedance.sdk.openadsdk.b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.m;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class l {
    private static volatile l a;
    private HandlerThread b;
    private final Handler c;
    private final Executor d = Executors.newCachedThreadPool();
    private b e = b.a();
    private Map<String, Object> f;

    private l() {
        if (this.b == null) {
            HandlerThread handlerThread;
            this.b = handlerThread = new HandlerThread("OpenAppSuccEvent_HandlerThread", 10);
            handlerThread.start();
        }
        this.c = new Handler(this.b.getLooper(), new Handler.Callback(){

            public boolean handleMessage(Message message) {
                if (message.what == 100) {
                    Object object = message.obj;
                    a a2 = null;
                    if (object != null) {
                        boolean bl = message.obj instanceof a;
                        a2 = null;
                        if (bl) {
                            a2 = (a)message.obj;
                        }
                    }
                    if (a2 != null) {
                        l.this.b(a2);
                    }
                }
                return true;
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static l a() {
        if (a != null) return a;
        Class<l> class_ = l.class;
        synchronized (l.class) {
            if (a != null) return a;
            a = new l();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    private void a(a a2) {
        if (a2 == null) {
            return;
        }
        a2.b();
        if (a2.a() * this.e.a > this.e.b) {
            this.c(a2.a(false));
            return;
        }
        Message message = this.c.obtainMessage();
        message.what = 100;
        message.obj = a2;
        this.c.sendMessageDelayed(message, (long)this.e.a);
    }

    private void b(a a2) {
        if (a2 == null) {
            return;
        }
        boolean bl = m.a().f();
        boolean bl2 = m.a().a(true);
        if (!bl && bl2) {
            this.a(a2);
            return;
        }
        if (a2.e == null) {
            a2.e = new HashMap();
        }
        a2.e.put((Object)"is_background", (Object)bl);
        a2.e.put((Object)"has_focus", (Object)bl2);
        this.c(a2.a(true));
    }

    private void c(a a2) {
        if (a2 == null) {
            return;
        }
        this.d.execute((Runnable)a2);
    }

    public l a(Map<String, Object> map) {
        this.f = map;
        return l.a();
    }

    public void a(q q2, String string2) {
        Message message = this.c.obtainMessage();
        message.what = 100;
        message.obj = a.a(q2, string2, this.f);
        message.sendToTarget();
        m.a().e();
    }

    private static class a
    implements Serializable,
    Runnable {
        public final AtomicInteger a = new AtomicInteger(0);
        public final AtomicBoolean b = new AtomicBoolean(false);
        public q c;
        public String d;
        public Map<String, Object> e;

        public a(q q2, String string2, Map<String, Object> map) {
            this.c = q2;
            this.d = string2;
            this.e = map;
        }

        public static a a(q q2, String string2, Map<String, Object> map) {
            return new a(q2, string2, map);
        }

        public int a() {
            return this.a.get();
        }

        public a a(boolean bl) {
            this.b.set(bl);
            return this;
        }

        public void b() {
            this.a.incrementAndGet();
        }

        public void run() {
            if (this.c != null && !TextUtils.isEmpty((CharSequence)this.d)) {
                q q2;
                String string2 = this.b.get() ? "dpl_success" : "dpl_failed";
                if (this.e == null) {
                    this.e = new HashMap();
                }
                if ((q2 = this.c) != null && q2.be() == 0) {
                    Map<String, Object> map = this.e;
                    q q3 = this.c;
                    boolean bl = q3 != null && !q3.c();
                    map.put((Object)"auto_click", (Object)bl);
                }
                this.e.put((Object)"lifeCycleInit", (Object)m.a().c());
                String string3 = m.a().d();
                if (!this.b.get()) {
                    this.e.put((Object)"activity_trace", (Object)string3);
                }
                c.a(this.c, this.d, string2, this.e);
                return;
            }
            com.bytedance.sdk.component.utils.l.b((String)"materialMeta or eventTag is null, pls check");
        }
    }

    private static class b {
        public int a = 300;
        public int b = 6000;

        private b() {
        }

        public static b a() {
            return new b();
        }
    }

}

