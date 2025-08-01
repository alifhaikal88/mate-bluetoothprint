/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.view.View
 *  android.view.ViewParent
 *  android.view.ViewTreeObserver
 *  android.view.ViewTreeObserver$OnPreDrawListener
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.ref.WeakReference
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.WeakHashMap
 */
package com.applovin.impl.mediation.nativeAds.a;

import android.os.Handler;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public class c {
    private final WeakHashMap<View, Integer> a = new WeakHashMap();
    private final Object b = new Object();
    private final Handler c = new Handler();
    private boolean d = false;
    private final WeakReference<View> e;
    private final ViewTreeObserver.OnPreDrawListener f;
    private a g;

    public c(View view) {
        this.e = new WeakReference((Object)view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            ViewTreeObserver.OnPreDrawListener onPreDrawListener;
            this.f = onPreDrawListener = new ViewTreeObserver.OnPreDrawListener(){

                public boolean onPreDraw() {
                    c.this.b();
                    return true;
                }
            };
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
            return;
        }
        this.f = null;
    }

    private void b() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.c.postDelayed(new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                Object object;
                Object object2 = object = c.this.b;
                synchronized (object2) {
                    c.this.d = false;
                    Iterator iterator = c.this.a.entrySet().iterator();
                    int n2 = -1;
                    int n3 = -1;
                    do {
                        if (!iterator.hasNext()) {
                            if (c.this.g == null) return;
                            c.this.g.a(n2, n3);
                            return;
                        }
                        Map.Entry entry = (Map.Entry)iterator.next();
                        View view = (View)entry.getKey();
                        if (!c.this.b(view)) continue;
                        Integer n4 = (Integer)entry.getValue();
                        if (n2 == -1 && n3 == -1) {
                            n2 = n4;
                            n3 = n4;
                            continue;
                        }
                        n2 = Math.min((int)n2, (int)((Integer)entry.getValue()));
                        n3 = Math.max((int)n3, (int)((Integer)entry.getValue()));
                    } while (true);
                }
            }
        }, 100L);
    }

    private boolean b(View view) {
        return view != null && view.getVisibility() == 0 && view.getParent() != null;
    }

    public void a() {
        this.g = null;
        View view = (View)this.e.get();
        if (view != null) {
            ViewTreeObserver.OnPreDrawListener onPreDrawListener;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (onPreDrawListener = this.f) != null) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            }
            this.e.clear();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(View view) {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.a.remove((Object)view);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(View view, int n2) {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.a.put((Object)view, (Object)n2);
            this.b();
            return;
        }
    }

    public void a(a a2) {
        this.g = a2;
    }

    public static interface a {
        public void a(int var1, int var2);
    }

}

