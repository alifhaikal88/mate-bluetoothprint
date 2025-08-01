/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  com.applovin.impl.mediation.a.d
 *  com.applovin.impl.mediation.nativeAds.a.a
 *  com.applovin.impl.mediation.nativeAds.a.b
 *  com.applovin.impl.mediation.nativeAds.a.b$a
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxError
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.mediation.nativeAds.MaxNativeAdViewBinder
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.mediation.nativeAds.adPlacer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.applovin.impl.mediation.a.d;
import com.applovin.impl.mediation.nativeAds.a.a;
import com.applovin.impl.mediation.nativeAds.a.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class MaxAdPlacer
implements b.a {
    private AppLovinSdkUtils.Size a = AppLovinSdkUtils.Size.ZERO;
    private MaxNativeAdViewBinder b;
    private final a c;
    private final b d;
    private Listener e;
    protected final y logger;
    protected final o sdk;

    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, Context context) {
        this(maxAdPlacerSettings, AppLovinSdk.getInstance((Context)context), context);
    }

    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, AppLovinSdk appLovinSdk, Context context) {
        o o2;
        y y2;
        this.sdk = o2 = appLovinSdk.a();
        this.logger = y2 = o2.F();
        this.c = new a(maxAdPlacerSettings);
        this.d = new b(maxAdPlacerSettings, context, (b.a)this);
        if (y.a()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Initializing ad placer with settings: ");
            stringBuilder.append((Object)maxAdPlacerSettings);
            y2.b("MaxAdPlacer", stringBuilder.toString());
        }
    }

    private void a() {
        int n2;
        while (this.d.b() && (n2 = this.c.a()) != -1) {
            if (y.a()) {
                y y2 = this.logger;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Placing ad at position: ");
                stringBuilder.append(n2);
                y2.b("MaxAdPlacer", stringBuilder.toString());
            }
            MaxAd maxAd = this.d.d();
            this.c.a(maxAd, n2);
            Listener listener = this.e;
            if (listener == null) continue;
            listener.onAdLoaded(n2);
        }
    }

    private void a(Collection<Integer> collection, Runnable runnable) {
        for (Integer n2 : collection) {
            MaxAd maxAd = this.c.c(n2.intValue());
            this.d.a(maxAd);
        }
        runnable.run();
        if (!collection.isEmpty()) {
            if (y.a()) {
                y y2 = this.logger;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Removed ");
                stringBuilder.append(collection.size());
                stringBuilder.append(" ads from stream: ");
                stringBuilder.append(collection);
                y2.b("MaxAdPlacer", stringBuilder.toString());
            }
            if (this.e != null) {
                for (Integer n3 : collection) {
                    this.e.onAdRemoved(n3);
                }
            }
        }
    }

    public void clearAds() {
        this.a((Collection<Integer>)this.c.b(), new Runnable(){

            public void run() {
                if (y.a()) {
                    MaxAdPlacer.this.logger.b("MaxAdPlacer", "Clearing all cached ads");
                }
                MaxAdPlacer.this.c.c();
                MaxAdPlacer.this.d.e();
            }
        });
    }

    public Collection<Integer> clearTrailingAds(final int n2) {
        final Collection collection = this.c.d(n2);
        if (!collection.isEmpty()) {
            this.a((Collection<Integer>)collection, new Runnable(){

                public void run() {
                    if (y.a()) {
                        y y2 = MaxAdPlacer.this.logger;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Clearing trailing ads after position ");
                        stringBuilder.append(n2);
                        y2.b("MaxAdPlacer", stringBuilder.toString());
                    }
                    MaxAdPlacer.this.c.a(collection);
                }
            });
        }
        return collection;
    }

    public void destroy() {
        if (y.a()) {
            this.logger.b("MaxAdPlacer", "Destroying ad placer");
        }
        this.clearAds();
        this.d.a();
    }

    public long getAdItemId(int n2) {
        if (this.isFilledPosition(n2)) {
            return -System.identityHashCode((Object)this.c.c(n2));
        }
        return 0L;
    }

    public AppLovinSdkUtils.Size getAdSize(int n2, int n3) {
        if (this.isFilledPosition(n2)) {
            boolean bl = this.a != AppLovinSdkUtils.Size.ZERO;
            int n4 = bl ? this.a.getWidth() : 360;
            int n5 = Math.min((int)n4, (int)n3);
            d d2 = (d)this.c.c(n2);
            if ("small_template_1".equalsIgnoreCase(d2.J())) {
                int n6 = bl ? this.a.getHeight() : 120;
                return new AppLovinSdkUtils.Size(n5, n6);
            }
            if ("medium_template_1".equalsIgnoreCase(d2.J())) {
                double d3;
                if (bl) {
                    double d4 = this.a.getWidth();
                    double d5 = this.a.getHeight();
                    Double.isNaN((double)d4);
                    Double.isNaN((double)d5);
                    d3 = d4 / d5;
                } else {
                    d3 = 1.2;
                }
                double d6 = n5;
                Double.isNaN((double)d6);
                return new AppLovinSdkUtils.Size(n5, (int)(d6 / d3));
            }
            if (bl) {
                return this.a;
            }
            if (d2.I() != null) {
                View view = d2.I().getMainView();
                return new AppLovinSdkUtils.Size(view.getMeasuredWidth(), view.getMeasuredHeight());
            }
        }
        return AppLovinSdkUtils.Size.ZERO;
    }

    public int getAdjustedCount(int n2) {
        return this.c.e(n2);
    }

    public int getAdjustedPosition(int n2) {
        return this.c.f(n2);
    }

    public int getOriginalPosition(int n2) {
        return this.c.g(n2);
    }

    public void insertItem(int n2) {
        if (y.a()) {
            y y2 = this.logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Inserting item at position: ");
            stringBuilder.append(n2);
            y2.b("MaxAdPlacer", stringBuilder.toString());
        }
        this.c.h(n2);
    }

    public boolean isAdPosition(int n2) {
        return this.c.a(n2);
    }

    public boolean isFilledPosition(int n2) {
        return this.c.b(n2);
    }

    public void loadAds() {
        if (y.a()) {
            this.logger.b("MaxAdPlacer", "Loading ads");
        }
        this.d.c();
    }

    public void moveItem(int n2, int n3) {
        this.c.b(n2, n3);
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        Listener listener = this.e;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    public void onNativeAdClicked(MaxAd maxAd) {
        Listener listener = this.e;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    public void onNativeAdLoadFailed(String string2, MaxError maxError) {
        if (y.a()) {
            y y2 = this.logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad failed to load: ");
            stringBuilder.append((Object)maxError);
            y2.e("MaxAdPlacer", stringBuilder.toString());
        }
    }

    public void onNativeAdLoaded() {
        if (y.a()) {
            this.logger.b("MaxAdPlacer", "Native ad enqueued");
        }
        this.a();
    }

    public void removeItem(final int n2) {
        List list = this.isFilledPosition(n2) ? Collections.singletonList((Object)n2) : Collections.emptyList();
        this.a((Collection<Integer>)list, new Runnable(){

            public void run() {
                if (y.a()) {
                    y y2 = MaxAdPlacer.this.logger;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Removing item at position: ");
                    stringBuilder.append(n2);
                    y2.b("MaxAdPlacer", stringBuilder.toString());
                }
                MaxAdPlacer.this.c.i(n2);
            }
        });
    }

    public void renderAd(int n2, ViewGroup viewGroup) {
        block15 : {
            MaxNativeAdView maxNativeAdView;
            block14 : {
                MaxAd maxAd;
                block13 : {
                    maxAd = this.c.c(n2);
                    if (maxAd == null) {
                        if (y.a()) {
                            y y2 = this.logger;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("An ad is not available for position: ");
                            stringBuilder.append(n2);
                            y2.b("MaxAdPlacer", stringBuilder.toString());
                        }
                        return;
                    }
                    maxNativeAdView = ((d)maxAd).I();
                    if (maxNativeAdView == null) break block13;
                    if (y.a()) {
                        y y3 = this.logger;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Using pre-rendered ad at position: ");
                        stringBuilder.append(n2);
                        y3.b("MaxAdPlacer", stringBuilder.toString());
                    }
                    break block14;
                }
                if (this.b == null) break block15;
                maxNativeAdView = new MaxNativeAdView(this.b, viewGroup.getContext());
                if (this.d.a(maxNativeAdView, maxAd)) {
                    if (y.a()) {
                        y y4 = this.logger;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Rendered ad at position: ");
                        stringBuilder.append(n2);
                        y4.b("MaxAdPlacer", stringBuilder.toString());
                    }
                } else if (y.a()) {
                    y y5 = this.logger;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to render ad at position: ");
                    stringBuilder.append(n2);
                    y5.e("MaxAdPlacer", stringBuilder.toString());
                }
            }
            for (int i2 = viewGroup.getChildCount(); i2 >= 0; --i2) {
                if (!(viewGroup.getChildAt(i2) instanceof MaxNativeAdView)) continue;
                viewGroup.removeViewAt(i2);
            }
            if (maxNativeAdView.getParent() != null) {
                ((ViewGroup)maxNativeAdView.getParent()).removeView((View)maxNativeAdView);
            }
            viewGroup.addView((View)maxNativeAdView, -1, -1);
            return;
        }
        if (y.a()) {
            y y6 = this.logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to render ad at position: ");
            stringBuilder.append(n2);
            stringBuilder.append(". If you're using a custom ad template, check that nativeAdViewBinder is set.");
            y6.e("MaxAdPlacer", stringBuilder.toString());
        }
    }

    public void setAdSize(int n2, int n3) {
        this.a = new AppLovinSdkUtils.Size(n2, n3);
    }

    public void setListener(Listener listener) {
        this.e = listener;
    }

    public void setNativeAdViewBinder(MaxNativeAdViewBinder maxNativeAdViewBinder) {
        this.b = maxNativeAdViewBinder;
    }

    public void updateFillablePositions(int n2, int n3) {
        this.c.a(n2, n3);
        if (n2 != -1 && n3 != -1) {
            this.a();
        }
    }

    public static interface Listener {
        public void onAdClicked(MaxAd var1);

        public void onAdLoaded(int var1);

        public void onAdRemoved(int var1);

        public void onAdRevenuePaid(MaxAd var1);
    }

}

