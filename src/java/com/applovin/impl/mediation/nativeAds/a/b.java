/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdRevenueListener
 *  com.applovin.mediation.MaxError
 *  com.applovin.mediation.nativeAds.MaxNativeAdListener
 *  com.applovin.mediation.nativeAds.MaxNativeAdLoader
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.LinkedList
 *  java.util.Queue
 */
package com.applovin.impl.mediation.nativeAds.a;

import android.content.Context;
import com.applovin.impl.mediation.d;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class b
extends MaxNativeAdListener
implements MaxAdRevenueListener {
    private final int a;
    private final MaxNativeAdLoader b;
    private final Queue<MaxAd> c = new LinkedList();
    private boolean d = false;
    private final Object e = new Object();
    private a f;

    public b(MaxAdPlacerSettings maxAdPlacerSettings, Context context, a a2) {
        MaxNativeAdLoader maxNativeAdLoader;
        this.a = maxAdPlacerSettings.getMaxPreloadedAdCount();
        this.f = a2;
        this.b = maxNativeAdLoader = new MaxNativeAdLoader(maxAdPlacerSettings.getAdUnitId(), context);
        maxNativeAdLoader.setNativeAdListener((MaxNativeAdListener)this);
        maxNativeAdLoader.setRevenueListener((MaxAdRevenueListener)this);
        maxNativeAdLoader.setPlacement(maxAdPlacerSettings.getPlacement());
        maxNativeAdLoader.setLocalExtraParameter("ad_request_type", (Object)d.a.f);
    }

    public void a() {
        this.f = null;
        this.e();
        this.b.destroy();
    }

    public void a(MaxAd maxAd) {
        this.b.destroy(maxAd);
    }

    public boolean a(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        return this.b.render(maxNativeAdView, maxAd);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            if (this.c.isEmpty()) return false;
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            if (!this.d && this.c.size() < this.a) {
                this.d = true;
                this.b.loadAd();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public MaxAd d() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            MaxAd maxAd = null;
            while (!this.c.isEmpty() && (maxAd == null || maxAd.getNativeAd().isExpired())) {
                maxAd = (MaxAd)this.c.remove();
            }
            this.c();
            return maxAd;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            Iterator iterator = this.c.iterator();
            do {
                if (!iterator.hasNext()) {
                    this.c.clear();
                    return;
                }
                this.a((MaxAd)iterator.next());
            } while (true);
        }
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        a a2 = this.f;
        if (a2 != null) {
            a2.onAdRevenuePaid(maxAd);
        }
    }

    public void onNativeAdClicked(MaxAd maxAd) {
        a a2 = this.f;
        if (a2 != null) {
            a2.onNativeAdClicked(maxAd);
        }
    }

    public void onNativeAdLoadFailed(String string2, MaxError maxError) {
        a a2 = this.f;
        if (a2 != null) {
            a2.onNativeAdLoadFailed(string2, maxError);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            this.c.add((Object)maxAd);
            this.d = false;
            this.c();
        }
        a a2 = this.f;
        if (a2 != null) {
            a2.onNativeAdLoaded();
        }
    }

    public static interface a {
        public void onAdRevenuePaid(MaxAd var1);

        public void onNativeAdClicked(MaxAd var1);

        public void onNativeAdLoadFailed(String var1, MaxError var2);

        public void onNativeAdLoaded();
    }

}

