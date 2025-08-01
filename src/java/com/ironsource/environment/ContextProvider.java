/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.ironsource.environment;

import android.app.Activity;
import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

public class ContextProvider {
    private static volatile ContextProvider d;
    private Activity a;
    private Context b;
    private ConcurrentHashMap<String, a> c = new ConcurrentHashMap();

    private ContextProvider() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ContextProvider getInstance() {
        if (d != null) return d;
        Class<ContextProvider> class_ = ContextProvider.class;
        synchronized (ContextProvider.class) {
            if (d != null) return d;
            d = new ContextProvider();
            // ** MonitorExit[var1] (shouldn't be in output)
            return d;
        }
    }

    public Context getApplicationContext() {
        Activity activity;
        Context context = this.b;
        if (context == null && (activity = this.a) != null) {
            context = activity.getApplicationContext();
        }
        return context;
    }

    public Activity getCurrentActiveActivity() {
        return this.a;
    }

    public void onPause(Activity activity) {
        if (activity != null) {
            Iterator iterator = this.c.values().iterator();
            while (iterator.hasNext()) {
                ((a)iterator.next()).onPause(activity);
            }
        }
    }

    public void onResume(Activity activity) {
        if (activity != null) {
            this.a = activity;
            Iterator iterator = this.c.values().iterator();
            while (iterator.hasNext()) {
                ((a)iterator.next()).onResume(this.a);
            }
        }
    }

    public void registerLifeCycleListener(a a2) {
        this.c.put((Object)a2.getClass().getSimpleName(), (Object)a2);
    }

    public void updateActivity(Activity activity) {
        if (activity != null) {
            this.a = activity;
        }
    }

    public void updateAppContext(Context context) {
        if (context != null) {
            this.b = context;
        }
    }

    public static interface a {
        public void onPause(Activity var1);

        public void onResume(Activity var1);
    }

}

