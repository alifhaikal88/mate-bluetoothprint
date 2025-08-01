/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  android.view.View
 *  android.view.Window
 *  com.bytedance.sdk.component.adexpress.a
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.b.a.a
 *  com.bytedance.sdk.openadsdk.j.b
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.o;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public class a
implements Application.ActivityLifecycleCallbacks {
    public static boolean a;
    public static long b;
    public static long c;
    private final AtomicBoolean d = new AtomicBoolean(false);
    private final a e = new a();
    private final c f = new c();
    private final b g = new b();
    private int h = 0;
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.a>> i = new CopyOnWriteArrayList();
    private HandlerThread j = null;
    private Handler k = null;
    private volatile WeakReference<Activity> l;
    private StringBuilder m = new StringBuilder();
    private boolean n;

    public a() {
        this.d();
    }

    private void a(Runnable runnable) {
        if (!this.j.isAlive()) {
            this.d();
        }
        this.k.post(runnable);
    }

    private void d() {
        HandlerThread handlerThread;
        this.j = handlerThread = new HandlerThread("lifecycle", 10);
        handlerThread.start();
        this.k = new Handler(this.j.getLooper());
    }

    private void e() {
        com.bytedance.sdk.openadsdk.b.a.a.a();
    }

    public void a(com.bytedance.sdk.component.adexpress.a a2) {
        WeakReference weakReference = new WeakReference((Object)a2);
        this.i.add((Object)weakReference);
    }

    public boolean a() {
        return this.d.get();
    }

    public boolean a(boolean bl) {
        if (this.l == null) {
            return bl;
        }
        Activity activity = (Activity)this.l.get();
        if (activity == null) {
            return bl;
        }
        Window window = activity.getWindow();
        if (window == null) {
            return bl;
        }
        return window.getDecorView().hasWindowFocus();
    }

    public void b() {
        this.n = true;
        this.m = new StringBuilder();
    }

    public boolean b(com.bytedance.sdk.component.adexpress.a a2) {
        WeakReference weakReference = new WeakReference((Object)a2);
        return this.i.remove((Object)weakReference);
    }

    public String c() {
        this.n = false;
        String string = this.m.toString();
        this.m = new StringBuilder();
        return string;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.n) {
            StringBuilder stringBuilder = this.m;
            stringBuilder.append("onCreated/");
            stringBuilder.append(activity.getLocalClassName());
            stringBuilder.append("/");
            stringBuilder.append(System.currentTimeMillis());
            stringBuilder.append(";");
        }
    }

    public void onActivityDestroyed(Activity activity) {
        if (this.i != null && this.i.size() > 0) {
            for (WeakReference weakReference : this.i) {
                if (weakReference == null || weakReference.get() == null) continue;
                try {
                    ((com.bytedance.sdk.component.adexpress.a)weakReference.get()).a(activity);
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }
        }
        if (this.l != null && this.l.get() == activity) {
            this.l = null;
        }
        if (this.n) {
            StringBuilder stringBuilder = this.m;
            stringBuilder.append("onDestroyed/");
            stringBuilder.append(activity.getLocalClassName());
            stringBuilder.append("/");
            stringBuilder.append(System.currentTimeMillis());
            stringBuilder.append(";");
        }
    }

    public void onActivityPaused(Activity activity) {
        int n2;
        this.h = n2 = -1 + this.h;
        if (n2 < 0) {
            this.h = 0;
        }
        if (ApmHelper.isIsInit()) {
            this.a(this.g);
        }
        if (this.n) {
            StringBuilder stringBuilder = this.m;
            stringBuilder.append("onPaused/");
            stringBuilder.append(activity.getLocalClassName());
            stringBuilder.append("/");
            stringBuilder.append(System.currentTimeMillis());
            stringBuilder.append(";");
        }
    }

    public void onActivityResumed(Activity activity) {
        this.a(this.f);
        if (!a) {
            b = System.currentTimeMillis();
            a = true;
        }
        this.l = new WeakReference((Object)activity);
        if (this.n) {
            StringBuilder stringBuilder = this.m;
            stringBuilder.append("onResumed/");
            stringBuilder.append(activity.getLocalClassName());
            stringBuilder.append("/");
            stringBuilder.append(System.currentTimeMillis());
            stringBuilder.append(";");
        }
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public void onActivityStarted(Activity activity) {
        this.h = 1 + this.h;
        this.d.set(false);
        if (this.n) {
            StringBuilder stringBuilder = this.m;
            stringBuilder.append("onStarted/");
            stringBuilder.append(activity.getLocalClassName());
            stringBuilder.append("/");
            stringBuilder.append(System.currentTimeMillis());
            stringBuilder.append(";");
        }
    }

    public void onActivityStopped(Activity activity) {
        if (this.h <= 0) {
            this.d.set(true);
        }
        if (this.a()) {
            a = false;
            l.b.set(false);
            c = System.currentTimeMillis();
        }
        d d2 = new d(b, c, this.a());
        this.a(d2);
        if (this.n) {
            StringBuilder stringBuilder = this.m;
            stringBuilder.append("onStopped/");
            stringBuilder.append(activity.getLocalClassName());
            stringBuilder.append("/");
            stringBuilder.append(System.currentTimeMillis());
            stringBuilder.append(";");
        }
    }

    static class a
    implements Runnable {
        a() {
        }

        public void run() {
            f.d().execute((Runnable)new h("reportPvFromBackGround"){

                public void run() {
                    ApmHelper.reportPvFromBackGround();
                }
            });
        }

    }

    class b
    implements Runnable {
        b() {
        }

        public void run() {
            if (ApmHelper.isIsInit()) {
                Handler handler = l.b();
                Message message = Message.obtain((Handler)handler, (Runnable)a.this.e);
                message.what = 1001;
                handler.sendMessageDelayed(message, 30000L);
            }
        }
    }

    class c
    implements Runnable {
        c() {
        }

        public void run() {
            l.b().removeMessages(1001);
            if (o.a() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.f.a.b();
        }
    }

    public class d
    implements Runnable {
        private long b = 0L;
        private long c = 0L;
        private boolean d = false;

        public d(long l2, long l3, boolean bl) {
            this.b = l2;
            this.c = l3;
            this.d = bl;
        }

        public void run() {
            if (this.d) {
                com.bytedance.sdk.openadsdk.j.b.a().a(this.b / 1000L, this.c / 1000L);
            }
            a.this.e();
        }
    }

}

