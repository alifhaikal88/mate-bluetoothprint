/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  androidx.lifecycle.Lifecycle
 *  androidx.lifecycle.Lifecycle$Event
 *  androidx.lifecycle.LifecycleObserver
 *  androidx.lifecycle.OnLifecycleEvent
 *  com.applovin.impl.adview.activity.b.a
 *  com.applovin.impl.adview.q
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.adview;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.applovin.impl.adview.activity.b.a;
import com.applovin.impl.adview.q;
import com.applovin.impl.sdk.o;
import java.util.concurrent.atomic.AtomicBoolean;

public class AppLovinFullscreenAdViewObserver
implements LifecycleObserver {
    private final o a;
    private final AtomicBoolean b = new AtomicBoolean(true);
    private a c;
    private q d;

    public AppLovinFullscreenAdViewObserver(Lifecycle lifecycle, q q2, o o2) {
        this.d = q2;
        this.a = o2;
        lifecycle.addObserver((LifecycleObserver)this);
    }

    @OnLifecycleEvent(value=Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        a a2;
        q q2 = this.d;
        if (q2 != null) {
            q2.a();
            this.d = null;
        }
        if ((a2 = this.c) != null) {
            a2.h();
            this.c.k();
            this.c = null;
        }
    }

    @OnLifecycleEvent(value=Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        a a2 = this.c;
        if (a2 != null) {
            a2.g();
            this.c.e();
        }
    }

    @OnLifecycleEvent(value=Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (this.b.getAndSet(false)) {
            return;
        }
        a a2 = this.c;
        if (a2 != null) {
            a2.f();
            this.c.a(0L);
        }
    }

    @OnLifecycleEvent(value=Lifecycle.Event.ON_STOP)
    public void onStop() {
        a a2 = this.c;
        if (a2 != null) {
            a2.j();
        }
    }

    public void setPresenter(a a2) {
        this.c = a2;
    }
}

