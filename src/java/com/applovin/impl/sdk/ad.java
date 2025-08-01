/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Rect
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.SystemClock
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.view.ViewTreeObserver
 *  android.view.ViewTreeObserver$OnPreDrawListener
 *  com.applovin.impl.mediation.a.b
 *  com.applovin.impl.mediation.a.d
 *  com.applovin.impl.mediation.a.e
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 */
package com.applovin.impl.sdk;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.applovin.impl.mediation.a.d;
import com.applovin.impl.mediation.a.e;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;

public class ad {
    private final y a;
    private final Object b = new Object();
    private final Rect c = new Rect();
    private final Handler d;
    private final Runnable e;
    private final ViewTreeObserver.OnPreDrawListener f;
    private final WeakReference<View> g;
    private final long h;
    private WeakReference<ViewTreeObserver> i = new WeakReference(null);
    private WeakReference<View> j = new WeakReference(null);
    private int k;
    private float l;
    private float m;
    private long n;
    private long o = Long.MIN_VALUE;

    public ad(final View view, o o2, a a2) {
        this.a = o2.F();
        this.h = (Long)o2.a(b.cl);
        this.d = new Handler(Looper.getMainLooper());
        this.g = new WeakReference((Object)view);
        this.e = new Runnable(new WeakReference((Object)a2)){
            final /* synthetic */ WeakReference a;
            {
                this.a = weakReference;
            }

            public void run() {
                View view = (View)ad.this.g.get();
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup)view : null;
                View view2 = (View)ad.this.j.get();
                if (viewGroup != null) {
                    if (view2 == null) {
                        return;
                    }
                    if (ad.this.b((View)viewGroup, view2)) {
                        ad.this.a;
                        if (y.a()) {
                            ad.this.a.b("VisibilityTracker", "View met visibility requirements. Logging visibility impression..");
                        }
                        ad.this.a();
                        a a2 = (a)this.a.get();
                        if (a2 != null) {
                            a2.onLogVisibilityImpression();
                            return;
                        }
                    } else {
                        ad.this.b();
                    }
                }
            }
        };
        this.f = new ViewTreeObserver.OnPreDrawListener(){

            public boolean onPreDraw() {
                ad.this.b();
                ad.this.b(view);
                return true;
            }
        };
    }

    private void a(View view) {
        View view2 = w.a((View)((View)this.g.get()));
        if (view2 == null) {
            view2 = w.a((View)view);
        }
        if (view2 == null) {
            if (y.a()) {
                this.a.b("VisibilityTracker", "Unable to set view tree observer due to no root view.");
            }
            return;
        }
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            if (y.a()) {
                this.a.d("VisibilityTracker", "Unable to set view tree observer since the view tree observer is not alive.");
            }
            return;
        }
        this.i = new WeakReference((Object)viewTreeObserver);
        viewTreeObserver.addOnPreDrawListener(this.f);
    }

    private boolean a(View view, View view2) {
        if (view2 != null && view2.getVisibility() == 0) {
            if (view.getParent() == null) {
                return false;
            }
            if (view2.getWidth() > 0) {
                long l2;
                if (view2.getHeight() <= 0) {
                    return false;
                }
                if (!view2.getGlobalVisibleRect(this.c)) {
                    return false;
                }
                long l3 = AppLovinSdkUtils.pxToDp((Context)view2.getContext(), (int)this.c.width()) * AppLovinSdkUtils.pxToDp((Context)view2.getContext(), (int)this.c.height());
                if (l3 < (long)this.k) {
                    return false;
                }
                long l4 = AppLovinSdkUtils.pxToDp((Context)view2.getContext(), (int)view2.getWidth()) * AppLovinSdkUtils.pxToDp((Context)view2.getContext(), (int)view2.getHeight());
                if (100.0f * ((float)l3 / (float)l4) < this.l) {
                    return false;
                }
                long l5 = this.c.width() * this.c.height();
                return !(100.0f * ((float)l5 / (float)(l2 = (long)(view2.getWidth() * view2.getHeight()))) < this.m);
            }
        }
        return false;
    }

    private void b() {
        this.d.postDelayed(this.e, this.h);
    }

    private void b(View view) {
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver)this.i.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f);
        } else if (view != null) {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnPreDrawListener(this.f);
            } else if (y.a()) {
                this.a.b("VisibilityTracker", "Could not remove on pre-draw listener. View tree observer is not alive.");
            }
        } else if (y.a()) {
            this.a.b("VisibilityTracker", "Could not remove on pre-draw listener. Root view is null.");
        }
        this.i.clear();
    }

    private boolean b(View view, View view2) {
        boolean bl = this.a(view, view2);
        boolean bl2 = false;
        if (bl) {
            if (this.o == Long.MIN_VALUE) {
                this.o = SystemClock.uptimeMillis();
            }
            long l2 = SystemClock.uptimeMillis() - this.o LCMP this.n;
            bl2 = false;
            if (l2 >= 0) {
                bl2 = true;
            }
        }
        return bl2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.d.removeMessages(0);
            this.b((View)this.g.get());
            this.o = Long.MIN_VALUE;
            this.j.clear();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n2, float f2, float f3, long l2, View view) {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            WeakReference weakReference;
            if (y.a()) {
                y y2 = this.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Tracking visibility for ");
                stringBuilder.append((Object)view);
                y2.b("VisibilityTracker", stringBuilder.toString());
            }
            this.a();
            this.j = weakReference = new WeakReference((Object)view);
            this.k = n2;
            this.l = f2;
            this.m = f3;
            this.n = l2;
            this.a((View)weakReference.get());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void a(e e2) {
        block4 : {
            View view;
            block3 : {
                block2 : {
                    if (!(e2 instanceof com.applovin.impl.mediation.a.b)) break block2;
                    view = e2.w();
                    break block3;
                }
                if (!(e2 instanceof d)) break block4;
                view = ((d)e2).I();
            }
            View view2 = view;
            this.a(e2.S(), e2.T(), e2.W(), e2.Y(), view2);
        }
    }

    public static interface a {
        public void onLogVisibilityImpression();
    }

}

