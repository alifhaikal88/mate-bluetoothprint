/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.AlertDialog
 *  android.content.Context
 *  android.graphics.Rect
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.VideoView
 *  com.adcolony.sdk.AdColonyInterstitialListener
 *  com.adcolony.sdk.c1
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.adcolony.sdk;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.VideoView;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAdOptions;
import com.adcolony.sdk.AdColonyAdSize;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyAdViewListener;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.AdColonyInterstitialListener;
import com.adcolony.sdk.AdColonyZone;
import com.adcolony.sdk.a0;
import com.adcolony.sdk.a1;
import com.adcolony.sdk.b1;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.c1;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k0;
import com.adcolony.sdk.o0;
import com.adcolony.sdk.p0;
import com.adcolony.sdk.y0;
import com.adcolony.sdk.z0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

class d {
    private ConcurrentHashMap<String, Runnable> a;
    private HashMap<String, com.adcolony.sdk.c> b;
    private ConcurrentHashMap<String, AdColonyInterstitial> c;
    private ConcurrentHashMap<String, AdColonyAdViewListener> d;
    private ConcurrentHashMap<String, AdColonyAdViewListener> e;
    private Map<String, AdColonyAdView> f;
    private final Object g = new Object();

    d() {
    }

    private void a(final AdColonyAdViewListener adColonyAdViewListener) {
        z0.b(new Runnable(this){

            public void run() {
                AdColonyAdViewListener adColonyAdViewListener2 = adColonyAdViewListener;
                adColonyAdViewListener2.onRequestNotFilled(AdColony.a(adColonyAdViewListener2.c()));
                if (!com.adcolony.sdk.a.c()) {
                    new e0.a().a("RequestNotFilled called for AdView due to a missing context. ").a(e0.i);
                }
            }
        });
    }

    private void a(AdColonyInterstitial adColonyInterstitial) {
        adColonyInterstitial.q();
        if (!com.adcolony.sdk.a.c()) {
            e0.a a2 = new e0.a().a("RequestNotFilled called due to a missing context. ");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial with adSessionId(");
            stringBuilder.append(adColonyInterstitial.b());
            stringBuilder.append(").");
            a2.a(stringBuilder.toString()).a(e0.i);
        }
    }

    private boolean d(h0 h02) {
        String string2 = c0.h(h02.a(), "ad_session_id");
        com.adcolony.sdk.c c2 = (com.adcolony.sdk.c)((Object)this.b.get((Object)string2));
        if (c2 == null) {
            this.a(h02.b(), string2);
            return false;
        }
        this.a(c2);
        return true;
    }

    private boolean f(h0 h02) {
        f1 f12 = h02.a();
        int n2 = c0.d(f12, "status");
        if (n2 != 5 && n2 != 1 && n2 != 0) {
            if (n2 == 6) {
                return false;
            }
            String string2 = c0.h(f12, "id");
            final AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)this.c.remove((Object)string2);
            final AdColonyInterstitialListener adColonyInterstitialListener = adColonyInterstitial == null ? null : adColonyInterstitial.getListener();
            if (adColonyInterstitialListener == null) {
                this.a(h02.b(), string2);
                return false;
            }
            z0.b(new Runnable(this){

                public void run() {
                    com.adcolony.sdk.a.b().e(false);
                    adColonyInterstitialListener.onClosed(adColonyInterstitial);
                }
            });
            adColonyInterstitial.o();
            adColonyInterstitial.a((com.adcolony.sdk.c)null);
            return true;
        }
        return false;
    }

    private boolean g(h0 h02) {
        String string2 = c0.h(h02.a(), "id");
        f1 f12 = c0.b();
        c0.a(f12, "id", string2);
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            c0.b(f12, "has_audio", false);
            h02.a(f12).c();
            return false;
        }
        boolean bl = z0.b(z0.a(context));
        double d2 = z0.a(z0.a(context));
        c0.b(f12, "has_audio", bl);
        c0.a(f12, "volume", d2);
        h02.a(f12).c();
        return bl;
    }

    private boolean j(h0 h02) {
        f1 f12 = h02.a();
        String string2 = h02.b();
        String string3 = c0.h(f12, "ad_session_id");
        int n2 = c0.d(f12, "view_id");
        com.adcolony.sdk.c c2 = (com.adcolony.sdk.c)((Object)this.b.get((Object)string3));
        if (c2 == null) {
            this.a(string2, string3);
            return false;
        }
        View view = (View)c2.e().get((Object)n2);
        if (view == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("");
            stringBuilder.append(n2);
            this.a(string2, stringBuilder.toString());
            return false;
        }
        c2.removeView(view);
        c2.addView(view, view.getLayoutParams());
        return true;
    }

    private boolean k(h0 h02) {
        f1 f12 = h02.a();
        String string2 = h02.b();
        String string3 = c0.h(f12, "ad_session_id");
        int n2 = c0.d(f12, "view_id");
        com.adcolony.sdk.c c2 = (com.adcolony.sdk.c)((Object)this.b.get((Object)string3));
        if (c2 == null) {
            this.a(string2, string3);
            return false;
        }
        View view = (View)c2.e().get((Object)n2);
        if (view == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("");
            stringBuilder.append(n2);
            this.a(string2, stringBuilder.toString());
            return false;
        }
        view.bringToFront();
        return true;
    }

    private boolean l(h0 h02) {
        f1 f12 = h02.a();
        String string2 = c0.h(f12, "id");
        AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)this.c.get((Object)string2);
        AdColonyAdView adColonyAdView = (AdColonyAdView)((Object)this.f.get((Object)string2));
        int n2 = c0.a(f12, "orientation", -1);
        boolean bl = adColonyAdView != null;
        if (adColonyInterstitial == null && !bl) {
            this.a(h02.b(), string2);
            return false;
        }
        c0.a(c0.b(), "id", string2);
        if (adColonyInterstitial != null) {
            adColonyInterstitial.a(n2);
            adColonyInterstitial.n();
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    AdColonyAdView a(String string2) {
        Object object;
        Object object2 = object = this.g;
        synchronized (object2) {
            return (AdColonyAdView)((Object)this.f.remove((Object)string2));
        }
    }

    void a() {
        for (AdColonyInterstitial adColonyInterstitial : this.c.values()) {
            if (adColonyInterstitial == null || !adColonyInterstitial.m()) continue;
            adColonyInterstitial.e("Controller was reloaded and current ad was closed");
            break;
        }
    }

    void a(Context context, f1 f12, String string2) {
        h0 h02 = new h0("AdSession.finish_fullscreen_ad", 0);
        c0.b(f12, "status", 1);
        h02.b(f12);
        new e0.a().a(string2).a(e0.h);
        ((com.adcolony.sdk.b)context).a(h02);
    }

    void a(final b1 b12, final String string2, final com.adcolony.sdk.c c2) {
        z0.b(new Runnable(){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl57 : RETURN : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.p(Method.java:396)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
                // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
                // org.benf.cfr.reader.b.a(Driver.java:128)
                // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
                // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
                // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
                // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
                // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
                // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
                // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
                // java.lang.Thread.run(Thread.java:929)
                throw new IllegalStateException("Decompilation failed");
            }
        });
    }

    void a(final com.adcolony.sdk.c c2) {
        z0.b(new Runnable(this){

            public void run() {
                for (int i2 = 0; i2 < c2.i().size(); ++i2) {
                    com.adcolony.sdk.a.b((String)c2.j().get(i2), (j0)c2.i().get(i2));
                }
                c2.j().clear();
                c2.i().clear();
                c2.removeAllViews();
                com.adcolony.sdk.c c22 = c2;
                c22.z = null;
                c22.y = null;
                for (b1 b12 : c22.n().values()) {
                    if (b12 instanceof com.adcolony.sdk.e) continue;
                    if (b12 instanceof c1) {
                        com.adcolony.sdk.a.b().a((k0)((c1)b12));
                        continue;
                    }
                    b12.l();
                }
                for (a1 a12 : c2.m().values()) {
                    a12.j();
                    a12.k();
                }
                c2.m().clear();
                c2.l().clear();
                c2.n().clear();
                c2.h().clear();
                c2.e().clear();
                c2.f().clear();
                c2.g().clear();
                c2.m = true;
            }
        });
        AdColonyAdView adColonyAdView = (AdColonyAdView)((Object)this.f.get((Object)c2.a()));
        if (adColonyAdView == null || adColonyAdView.d()) {
            this.b.remove((Object)c2.a());
            c2.y = null;
        }
    }

    void a(final String string2, AdColonyAdViewListener adColonyAdViewListener, AdColonyAdSize adColonyAdSize, AdColonyAdOptions adColonyAdOptions, final long l2) {
        f1 f12;
        final String string3 = z0.a();
        float f2 = com.adcolony.sdk.a.b().n().s();
        f1 f13 = c0.b();
        c0.a(f13, "zone_id", string2);
        c0.b(f13, "type", 1);
        c0.b(f13, "width_pixels", (int)(f2 * (float)adColonyAdSize.getWidth()));
        c0.b(f13, "height_pixels", (int)(f2 * (float)adColonyAdSize.getHeight()));
        c0.b(f13, "width", adColonyAdSize.getWidth());
        c0.b(f13, "height", adColonyAdSize.getHeight());
        c0.a(f13, "id", string3);
        if (adColonyAdOptions != null && (f12 = adColonyAdOptions.d) != null) {
            c0.a(f13, "options", f12);
        }
        adColonyAdViewListener.a(string2);
        adColonyAdViewListener.a(adColonyAdSize);
        this.d.put((Object)string3, (Object)adColonyAdViewListener);
        ConcurrentHashMap<String, Runnable> concurrentHashMap = this.a;
        Runnable runnable = new Runnable(){

            public void run() {
                d.this.a.remove((Object)string3);
                AdColonyAdViewListener adColonyAdViewListener = (AdColonyAdViewListener)d.this.d.remove((Object)string3);
                if (adColonyAdViewListener != null) {
                    adColonyAdViewListener.onRequestNotFilled(AdColony.a(string2));
                    f1 f12 = c0.b();
                    c0.a(f12, "id", string3);
                    c0.a(f12, "zone_id", string2);
                    c0.b(f12, "type", 1);
                    c0.b(f12, "request_fail_reason", 26);
                    new h0("AdSession.on_request_failure", 1, f12).c();
                    e0.a a2 = new e0.a().a("RequestNotFilled called due to a native timeout. ");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Timeout set to: ");
                    stringBuilder.append(com.adcolony.sdk.a.b().d());
                    stringBuilder.append(" ms. ");
                    e0.a a3 = a2.a(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("AdView request time allowed: ");
                    stringBuilder2.append(l2);
                    stringBuilder2.append(" ms. ");
                    e0.a a4 = a3.a(stringBuilder2.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("AdView with adSessionId(");
                    stringBuilder3.append(string3);
                    stringBuilder3.append(") - request failed.");
                    a4.a(stringBuilder3.toString()).a(e0.i);
                }
            }
        };
        concurrentHashMap.put((Object)string3, (Object)runnable);
        new h0("AdSession.on_request", 1, f13).c();
        z0.a((Runnable)this.a.get((Object)string3), l2);
    }

    void a(final String string2, AdColonyInterstitialListener adColonyInterstitialListener, AdColonyAdOptions adColonyAdOptions, final long l2) {
        final String string3 = z0.a();
        com.adcolony.sdk.k k2 = com.adcolony.sdk.a.b();
        AdColonyInterstitial adColonyInterstitial = new AdColonyInterstitial(string3, adColonyInterstitialListener, string2);
        f1 f12 = c0.b();
        c0.a(f12, "zone_id", string2);
        c0.b(f12, "fullscreen", true);
        Rect rect = k2.n().w();
        c0.b(f12, "width", rect.width());
        c0.b(f12, "height", rect.height());
        c0.b(f12, "type", 0);
        c0.a(f12, "id", string3);
        if (adColonyAdOptions != null && adColonyAdOptions.d != null) {
            adColonyInterstitial.a(adColonyAdOptions);
            c0.a(f12, "options", adColonyAdOptions.d);
        }
        this.c.put((Object)string3, (Object)adColonyInterstitial);
        ConcurrentHashMap<String, Runnable> concurrentHashMap = this.a;
        Runnable runnable = new Runnable(){

            public void run() {
                d.this.a.remove((Object)string3);
                AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)d.this.c.remove((Object)string3);
                AdColonyInterstitialListener adColonyInterstitialListener = adColonyInterstitial == null ? null : adColonyInterstitial.getListener();
                if (adColonyInterstitialListener != null) {
                    adColonyInterstitialListener.onRequestNotFilled(AdColony.a(string2));
                    f1 f12 = c0.b();
                    c0.a(f12, "id", string3);
                    c0.a(f12, "zone_id", string2);
                    c0.b(f12, "type", 0);
                    c0.b(f12, "request_fail_reason", 26);
                    new h0("AdSession.on_request_failure", 1, f12).c();
                    e0.a a2 = new e0.a().a("RequestNotFilled called due to a native timeout. ");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Timeout set to: ");
                    stringBuilder.append(com.adcolony.sdk.a.b().d());
                    stringBuilder.append(" ms. ");
                    e0.a a3 = a2.a(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Interstitial request time allowed: ");
                    stringBuilder2.append(l2);
                    stringBuilder2.append(" ms. ");
                    e0.a a4 = a3.a(stringBuilder2.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Interstitial with adSessionId(");
                    stringBuilder3.append(string3);
                    stringBuilder3.append(") - request failed.");
                    a4.a(stringBuilder3.toString()).a(e0.i);
                }
            }
        };
        concurrentHashMap.put((Object)string3, (Object)runnable);
        new h0("AdSession.on_request", 1, f12).c();
        z0.a((Runnable)this.a.get((Object)string3), l2);
    }

    void a(String string2, String string3) {
        new e0.a().a("Message '").a(string2).a("' sent with invalid id: ").a(string3).a(e0.h);
    }

    boolean a(h0 h02) {
        String string2 = c0.h(h02.a(), "id");
        AdColonyAdViewListener adColonyAdViewListener = (AdColonyAdViewListener)this.d.remove((Object)string2);
        if (adColonyAdViewListener == null) {
            this.a(h02.b(), string2);
            return false;
        }
        z0.c((Runnable)this.a.remove((Object)string2));
        this.a(adColonyAdViewListener);
        return true;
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
    void b() {
        Object object;
        HashSet hashSet = new HashSet();
        Object object2 = object = this.g;
        // MONITORENTER : object2
        for (String string2 : this.e.keySet()) {
            AdColonyAdViewListener adColonyAdViewListener = (AdColonyAdViewListener)this.e.remove((Object)string2);
            if (adColonyAdViewListener == null) continue;
            hashSet.add((Object)adColonyAdViewListener);
        }
        for (String string3 : this.d.keySet()) {
            AdColonyAdViewListener adColonyAdViewListener = (AdColonyAdViewListener)this.d.remove((Object)string3);
            if (adColonyAdViewListener == null) continue;
            hashSet.add((Object)adColonyAdViewListener);
        }
        // MONITOREXIT : object2
        Iterator iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            this.a((AdColonyAdViewListener)iterator.next());
        }
        Iterator iterator2 = this.c.keySet().iterator();
        while (iterator2.hasNext()) {
            String string4 = (String)iterator2.next();
            AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)this.c.get((Object)string4);
            if (adColonyInterstitial == null || !adColonyInterstitial.l()) continue;
            this.c.remove((Object)string4);
            this.a(adColonyInterstitial);
        }
        return;
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : object2
                throw throwable;
            }
        }
    }

    boolean b(final h0 h02) {
        final String string2 = c0.h(h02.a(), "id");
        final AdColonyAdViewListener adColonyAdViewListener = (AdColonyAdViewListener)this.d.remove((Object)string2);
        if (adColonyAdViewListener == null) {
            this.a(h02.b(), string2);
            return false;
        }
        this.e.put((Object)string2, (Object)adColonyAdViewListener);
        z0.c((Runnable)this.a.remove((Object)string2));
        final Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            this.a(adColonyAdViewListener);
            return false;
        }
        Runnable runnable = new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                AdColonyAdView adColonyAdView;
                Object object;
                try {
                    adColonyAdView = new AdColonyAdView(context, h02, adColonyAdViewListener);
                }
                catch (RuntimeException runtimeException) {
                    new e0.a().a(runtimeException.toString()).a(e0.i);
                    adColonyAdView = null;
                }
                Object object2 = object = d.this.g;
                synchronized (object2) {
                    if (d.this.e.remove((Object)string2) == null) {
                        return;
                    }
                    if (adColonyAdView == null) {
                        d.this.a(adColonyAdViewListener);
                        return;
                    }
                    d.this.f.put((Object)string2, (Object)adColonyAdView);
                }
                adColonyAdView.setOmidManager(adColonyAdViewListener.b());
                adColonyAdView.e();
                adColonyAdViewListener.a((p0)null);
                adColonyAdViewListener.onRequestFilled(adColonyAdView);
            }
        };
        z0.b(runnable);
        return true;
    }

    HashMap<String, com.adcolony.sdk.c> c() {
        return this.b;
    }

    boolean c(h0 h02) {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return false;
        }
        f1 f12 = h02.a();
        String string2 = c0.h(f12, "ad_session_id");
        com.adcolony.sdk.c c2 = new com.adcolony.sdk.c(context.getApplicationContext(), string2);
        c2.j(h02);
        this.b.put((Object)string2, (Object)c2);
        if (c0.d(f12, "width") == 0) {
            AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)this.c.get((Object)string2);
            if (adColonyInterstitial == null) {
                this.a(h02.b(), string2);
                return false;
            }
            adColonyInterstitial.a(c2);
        } else {
            c2.c(false);
        }
        f1 f13 = c0.b();
        c0.b(f13, "success", true);
        h02.a(f13).c();
        return true;
    }

    Map<String, AdColonyAdView> d() {
        return this.f;
    }

    ConcurrentHashMap<String, AdColonyAdViewListener> e() {
        return this.d;
    }

    boolean e(h0 h02) {
        f1 f12 = h02.a();
        String string2 = c0.h(f12, "id");
        if (c0.d(f12, "type") == 0) {
            AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)this.c.remove((Object)string2);
            if (com.adcolony.sdk.a.c() && adColonyInterstitial != null && adColonyInterstitial.p()) {
                z0.b(new Runnable(this){

                    public void run() {
                        com.adcolony.sdk.r r2 = com.adcolony.sdk.a.b().o();
                        if (r2.a() != null) {
                            r2.a().dismiss();
                            r2.a((AlertDialog)null);
                        }
                    }
                });
            } else {
                this.a(h02.b(), string2);
            }
        }
        return true;
    }

    ConcurrentHashMap<String, AdColonyInterstitial> f() {
        return this.c;
    }

    List<AdColonyInterstitial> g() {
        ArrayList arrayList = new ArrayList();
        for (AdColonyInterstitial adColonyInterstitial : this.f().values()) {
            if (adColonyInterstitial.isExpired()) continue;
            arrayList.add((Object)adColonyInterstitial);
        }
        return arrayList;
    }

    void h() {
        this.a = new ConcurrentHashMap();
        this.b = new HashMap();
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
        this.e = new ConcurrentHashMap();
        this.f = Collections.synchronizedMap((Map)new HashMap());
        com.adcolony.sdk.a.a("AdContainer.create", new j0(){

            @Override
            public void a(final h0 h02) {
                z0.b(new Runnable(){

                    public void run() {
                        d.this.c(h02);
                    }
                });
            }

        });
        com.adcolony.sdk.a.a("AdContainer.destroy", new j0(){

            @Override
            public void a(final h0 h02) {
                z0.b(new Runnable(){

                    public void run() {
                        d.this.d(h02);
                    }
                });
            }

        });
        com.adcolony.sdk.a.a("AdContainer.move_view_to_index", new j0(){

            @Override
            public void a(h0 h02) {
                d.this.k(h02);
            }
        });
        com.adcolony.sdk.a.a("AdContainer.move_view_to_front", new j0(){

            @Override
            public void a(h0 h02) {
                d.this.j(h02);
            }
        });
        com.adcolony.sdk.a.a("AdSession.finish_fullscreen_ad", new j0(){

            @Override
            public void a(h0 h02) {
                d.this.f(h02);
            }
        });
        com.adcolony.sdk.a.a("AdSession.start_fullscreen_ad", new j0(){

            @Override
            public void a(h0 h02) {
                d.this.l(h02);
            }
        });
        com.adcolony.sdk.a.a("AdSession.ad_view_available", new j0(){

            @Override
            public void a(h0 h02) {
                d.this.b(h02);
            }
        });
        com.adcolony.sdk.a.a("AdSession.ad_view_unavailable", new j0(){

            @Override
            public void a(h0 h02) {
                d.this.a(h02);
            }
        });
        com.adcolony.sdk.a.a("AdSession.expiring", new j0(){

            @Override
            public void a(h0 h02) {
                d.this.e(h02);
            }
        });
        com.adcolony.sdk.a.a("AdSession.audio_stopped", new j0(){

            @Override
            public void a(final h0 h02) {
                z0.b(new Runnable(){

                    public void run() {
                        AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)d.this.c.get((Object)c0.h(h02.a(), "id"));
                        if (adColonyInterstitial != null && adColonyInterstitial.getListener() != null) {
                            adColonyInterstitial.getListener().onAudioStopped(adColonyInterstitial);
                        }
                    }
                });
            }

        });
        com.adcolony.sdk.a.a("AdSession.audio_started", new j0(){

            @Override
            public void a(final h0 h02) {
                z0.b(new Runnable(){

                    public void run() {
                        AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)d.this.c.get((Object)c0.h(h02.a(), "id"));
                        if (adColonyInterstitial != null && adColonyInterstitial.getListener() != null) {
                            adColonyInterstitial.getListener().onAudioStarted(adColonyInterstitial);
                        }
                    }
                });
            }

        });
        com.adcolony.sdk.a.a("AdSession.interstitial_available", new j0(){

            @Override
            public void a(h0 h02) {
                d.this.i(h02);
            }
        });
        com.adcolony.sdk.a.a("AdSession.interstitial_unavailable", new j0(){

            @Override
            public void a(h0 h02) {
                d.this.h(h02);
            }
        });
        com.adcolony.sdk.a.a("AdSession.has_audio", new j0(){

            @Override
            public void a(h0 h02) {
                d.this.g(h02);
            }
        });
        com.adcolony.sdk.a.a("WebView.prepare", new j0(this){

            @Override
            public void a(h0 h02) {
                f1 f12 = c0.b();
                c0.b(f12, "success", true);
                h02.a(f12).c();
            }
        });
        com.adcolony.sdk.a.a("AdSession.expanded", new j0(this){

            @Override
            public void a(final h0 h02) {
                z0.b(new Runnable(this){

                    public void run() {
                        h0 h022 = h02;
                        h022.a(h022.a()).c();
                    }
                });
            }

        });
        com.adcolony.sdk.a.a("AdColony.odt_event", new j0(this){

            @Override
            public void a(h0 h02) {
                o0.c().a(h02);
            }
        });
    }

    boolean h(h0 h02) {
        String string2 = c0.h(h02.a(), "id");
        AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)this.c.remove((Object)string2);
        AdColonyInterstitialListener adColonyInterstitialListener = adColonyInterstitial == null ? null : adColonyInterstitial.getListener();
        if (adColonyInterstitialListener == null) {
            this.a(h02.b(), string2);
            return false;
        }
        z0.c((Runnable)this.a.remove((Object)string2));
        this.a(adColonyInterstitial);
        return true;
    }

    boolean i(final h0 h02) {
        f1 f12 = h02.a();
        String string2 = c0.h(f12, "id");
        final AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)this.c.get((Object)string2);
        if (adColonyInterstitial != null) {
            if (adColonyInterstitial.j()) {
                return false;
            }
            final AdColonyInterstitialListener adColonyInterstitialListener = adColonyInterstitial.getListener();
            if (adColonyInterstitialListener == null) {
                this.a(h02.b(), string2);
                return false;
            }
            z0.c((Runnable)this.a.remove((Object)string2));
            if (!com.adcolony.sdk.a.c()) {
                this.a(adColonyInterstitial);
                return false;
            }
            adColonyInterstitial.t();
            adColonyInterstitial.a(c0.h(f12, "ad_id"));
            adColonyInterstitial.c(c0.h(f12, "creative_id"));
            adColonyInterstitial.d(c0.h(f12, "ad_request_id"));
            z0.b(new Runnable(this){

                /*
                 * Exception decompiling
                 */
                public void run() {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl53 : ALOAD_0 : trying to set 1 previously set to 0
                    // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                    // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                    // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                    // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                    // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                    // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                    // org.benf.cfr.reader.entities.g.p(Method.java:396)
                    // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                    // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                    // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
                    // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
                    // org.benf.cfr.reader.b.a(Driver.java:128)
                    // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
                    // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
                    // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
                    // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
                    // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
                    // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
                    // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
                    // java.lang.Thread.run(Thread.java:929)
                    throw new IllegalStateException("Decompilation failed");
                }
            });
            return true;
        }
        return false;
    }

}

