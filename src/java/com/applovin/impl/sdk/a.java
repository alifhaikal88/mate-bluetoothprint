/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.content.Context
 *  android.os.Bundle
 *  com.applovin.impl.sdk.utils.a
 *  java.lang.Object
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 */
package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.applovin.impl.sdk.y;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class a
implements Application.ActivityLifecycleCallbacks {
    private final List<com.applovin.impl.sdk.utils.a> a = Collections.synchronizedList((List)new ArrayList());
    private WeakReference<Activity> b = new WeakReference(null);
    private WeakReference<Activity> c = new WeakReference(null);

    public a(Context context) {
        y.f("AppLovinSdk", "Attaching Activity lifecycle manager...");
        if (context instanceof Activity) {
            Activity activity = (Activity)context;
            this.b = new WeakReference((Object)activity);
            if (activity.hasWindowFocus()) {
                this.c = this.b;
            }
        }
        ((Application)context.getApplicationContext()).registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)this);
    }

    public Activity a() {
        return (Activity)this.b.get();
    }

    public void a(com.applovin.impl.sdk.utils.a a2) {
        this.a.add((Object)a2);
    }

    public Activity b() {
        return (Activity)this.c.get();
    }

    public void b(com.applovin.impl.sdk.utils.a a2) {
        this.a.remove((Object)a2);
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator iterator = new ArrayList(this.a).iterator();
        while (iterator.hasNext()) {
            ((com.applovin.impl.sdk.utils.a)iterator.next()).onActivityCreated(activity, bundle);
        }
    }

    public void onActivityDestroyed(Activity activity) {
        Iterator iterator = new ArrayList(this.a).iterator();
        while (iterator.hasNext()) {
            ((com.applovin.impl.sdk.utils.a)iterator.next()).onActivityDestroyed(activity);
        }
    }

    public void onActivityPaused(Activity activity) {
        this.c = new WeakReference(null);
        Iterator iterator = new ArrayList(this.a).iterator();
        while (iterator.hasNext()) {
            ((com.applovin.impl.sdk.utils.a)iterator.next()).onActivityPaused(activity);
        }
    }

    public void onActivityResumed(Activity activity) {
        WeakReference weakReference;
        this.b = weakReference = new WeakReference((Object)activity);
        this.c = weakReference;
        Iterator iterator = new ArrayList(this.a).iterator();
        while (iterator.hasNext()) {
            ((com.applovin.impl.sdk.utils.a)iterator.next()).onActivityResumed(activity);
        }
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Iterator iterator = new ArrayList(this.a).iterator();
        while (iterator.hasNext()) {
            ((com.applovin.impl.sdk.utils.a)iterator.next()).onActivitySaveInstanceState(activity, bundle);
        }
    }

    public void onActivityStarted(Activity activity) {
        Iterator iterator = new ArrayList(this.a).iterator();
        while (iterator.hasNext()) {
            ((com.applovin.impl.sdk.utils.a)iterator.next()).onActivityStarted(activity);
        }
    }

    public void onActivityStopped(Activity activity) {
        Iterator iterator = new ArrayList(this.a).iterator();
        while (iterator.hasNext()) {
            ((com.applovin.impl.sdk.utils.a)iterator.next()).onActivityStopped(activity);
        }
    }
}

