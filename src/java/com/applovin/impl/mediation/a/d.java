/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.os.SystemClock
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.nativeAds.MaxNativeAd
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  java.lang.Boolean
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.a;

import android.os.Bundle;
import android.os.SystemClock;
import com.applovin.impl.mediation.a.a;
import com.applovin.impl.mediation.a.e;
import com.applovin.impl.mediation.g;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class d
extends e
implements com.applovin.impl.sdk.ad.g {
    private final AtomicBoolean c = new AtomicBoolean();
    private final AtomicBoolean d = new AtomicBoolean();

    public d(int n2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, o o2) {
        super(n2, map, jSONObject, jSONObject2, null, o2);
    }

    private d(d d2, g g2) {
        super(d2.H(), d2.ak(), d2.aa(), d2.Z(), g2, d2.b);
    }

    private long O() {
        long l2 = this.b("ad_expiration_ms", -1L);
        if (l2 < 0L) {
            l2 = this.a("ad_expiration_ms", (Long)this.b.a(com.applovin.impl.sdk.c.a.D));
        }
        return l2;
    }

    public MaxNativeAdView I() {
        return this.a.c();
    }

    public String J() {
        return BundleUtils.getString("template", "", this.al());
    }

    public boolean K() {
        return this.b("inacc", (Boolean)this.b.a(com.applovin.impl.sdk.c.a.V));
    }

    public boolean L() {
        return this.a == null;
    }

    public AtomicBoolean M() {
        return this.c;
    }

    public AtomicBoolean N() {
        return this.d;
    }

    @Override
    public long U() {
        long l2 = SystemClock.elapsedRealtime() - this.C();
        return this.O() - l2;
    }

    @Override
    public void V() {
        MaxNativeAd maxNativeAd = this.getNativeAd();
        if (maxNativeAd != null) {
            maxNativeAd.setExpired();
        }
    }

    @Override
    public a a(g g2) {
        return new d(this, g2);
    }

    public void a(MaxNativeAdView maxNativeAdView) {
        this.a.a(maxNativeAdView);
    }
}

