/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.ViewGroup
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.mediation.ads;

import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.a.d;
import com.applovin.impl.mediation.a.e;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.ac;
import com.applovin.impl.sdk.ad;
import com.applovin.impl.sdk.ad.g;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import java.util.concurrent.atomic.AtomicBoolean;

public class b
implements ad.a {
    private final o a;
    private final d b;
    private final ad c;
    private final ac d;
    private final a.a e;

    public b(d d2, ViewGroup viewGroup, a.a a2, o o2) {
        ad ad2;
        this.a = o2;
        this.b = d2;
        this.e = a2;
        this.d = new ac((View)viewGroup, o2);
        this.c = ad2 = new ad((View)viewGroup, o2, this);
        ad2.a(d2);
        o2.F();
        if (y.a()) {
            y y2 = o2.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Created new MaxNativeAdView (");
            stringBuilder.append((Object)this);
            stringBuilder.append(")");
            y2.b("MaxNativeAdView", stringBuilder.toString());
        }
    }

    private void a(long l2) {
        if (this.b.N().compareAndSet(false, true)) {
            this.a.F();
            if (y.a()) {
                this.a.F().b("MaxNativeAdView", "Scheduling viewability impression for ad...");
            }
            this.a.am().processViewabilityAdImpressionPostback(this.b, l2, this.e);
        }
    }

    public void a() {
        this.c.a();
    }

    public void b() {
        this.a.F();
        if (y.a()) {
            this.a.F().b("MaxNativeAdView", "Handling view attached to window");
        }
        if (this.b.M().compareAndSet(false, true)) {
            this.a.F();
            if (y.a()) {
                this.a.F().b("MaxNativeAdView", "Scheduling impression for ad manually...");
            }
            if (this.b.getNativeAd().isExpired()) {
                y.j("MaxNativeAdView", "Attempting to display an expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            } else {
                this.a.R().a(this.b);
            }
            this.a.am().processRawAdImpressionPostback(this.b, this.e);
        }
    }

    public d c() {
        return this.b;
    }

    @Override
    public void onLogVisibilityImpression() {
        this.a(this.d.a(this.b));
    }
}

