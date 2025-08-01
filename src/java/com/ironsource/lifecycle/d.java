/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.os.Bundle
 *  com.ironsource.lifecycle.b
 *  com.ironsource.lifecycle.b$a
 *  com.ironsource.lifecycle.c
 *  com.ironsource.lifecycle.e
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.lifecycle.IronsourceLifecycleProvider;
import com.ironsource.lifecycle.b;
import com.ironsource.lifecycle.c;
import com.ironsource.lifecycle.e;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public final class d
implements Application.ActivityLifecycleCallbacks {
    static AtomicBoolean a;
    private static d i;
    int b = 0;
    int c = 0;
    boolean d = true;
    boolean e = true;
    int f = e.a;
    Runnable g = new Runnable(this){
        private /* synthetic */ d a;
        {
            this.a = d2;
        }

        public final void run() {
            d.a(this.a);
            this.a.c();
        }
    };
    private String h = "IronsourceLifecycleManager";
    private List<c> j = new CopyOnWriteArrayList();
    private b.a k = new b.a(this){
        private /* synthetic */ d a;
        {
            this.a = d2;
        }

        public final void a(Activity activity) {
            d d2 = this.a;
            d2.b = 1 + d2.b;
            if (d2.b == 1 && d2.e) {
                IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new Runnable(d2){
                    private /* synthetic */ d a;
                    {
                        this.a = d2;
                    }

                    public final void run() {
                        Iterator iterator = this.a.j.iterator();
                        while (iterator.hasNext()) {
                            ((c)iterator.next()).a();
                        }
                    }
                });
                d2.e = false;
                d2.f = e.b;
            }
        }

        public final void b(Activity activity) {
            d d2 = this.a;
            d2.c = 1 + d2.c;
            if (d2.c == 1) {
                if (d2.d) {
                    IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new Runnable(d2){
                        private /* synthetic */ d a;
                        {
                            this.a = d2;
                        }

                        public final void run() {
                            Iterator iterator = this.a.j.iterator();
                            while (iterator.hasNext()) {
                                iterator.next();
                            }
                        }
                    });
                    d2.d = false;
                    d2.f = e.c;
                    return;
                }
                IronSourceThreadManager.INSTANCE.removeUiThreadTask(d2.g);
            }
        }
    };

    static {
        i = new d();
        a = new AtomicBoolean(false);
    }

    public static d a() {
        return i;
    }

    static /* synthetic */ void a(d d2) {
        if (d2.c == 0) {
            d2.d = true;
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new Runnable(d2){
                private /* synthetic */ d a;
                {
                    this.a = d2;
                }

                public final void run() {
                    Iterator iterator = this.a.j.iterator();
                    while (iterator.hasNext()) {
                        iterator.next();
                    }
                }
            });
            d2.f = e.d;
        }
    }

    private void c() {
        if (this.b == 0 && this.d) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new Runnable(this){
                private /* synthetic */ d a;
                {
                    this.a = d2;
                }

                public final void run() {
                    Iterator iterator = this.a.j.iterator();
                    while (iterator.hasNext()) {
                        ((c)iterator.next()).b();
                    }
                }
            });
            this.e = true;
            this.f = e.e;
        }
    }

    public final void a(c c2) {
        if (IronsourceLifecycleProvider.a() && c2 != null && !this.j.contains((Object)c2)) {
            this.j.add((Object)c2);
        }
    }

    public final void b(c c2) {
        if (this.j.contains((Object)c2)) {
            this.j.remove((Object)c2);
        }
    }

    public final boolean b() {
        return this.f == e.e;
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b.b((Activity)activity);
        b b2 = b.a((Activity)activity);
        if (b2 != null) {
            b2.a = this.k;
        }
    }

    public final void onActivityDestroyed(Activity activity) {
    }

    public final void onActivityPaused(Activity activity) {
        int n2;
        this.c = n2 = -1 + this.c;
        if (n2 == 0) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(this.g, 700L);
        }
    }

    public final void onActivityResumed(Activity activity) {
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public final void onActivityStarted(Activity activity) {
    }

    public final void onActivityStopped(Activity activity) {
        this.b = -1 + this.b;
        this.c();
    }

}

