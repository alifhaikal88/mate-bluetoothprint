/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.AppLovinError
 *  com.applovin.impl.sdk.ad.d
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.k
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.i
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.nativeAd;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.e.k;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.nativeAd.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.i;
import org.json.JSONObject;

public class c
extends k {
    private final AppLovinNativeAdLoadListener b;

    public c(com.applovin.impl.sdk.ad.d d2, String string2, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, o o2) {
        super(d2, string2, o2);
        this.b = appLovinNativeAdLoadListener;
    }

    protected com.applovin.impl.sdk.e.d a(JSONObject jSONObject) {
        return new d(jSONObject, this.b, this.f);
    }

    protected void a(int n2, String string2) {
        super.a(n2, string2);
        this.b.onNativeAdLoadFailed(new AppLovinError(n2, string2));
    }

    protected String b() {
        return i.j((o)this.f);
    }

    protected String c() {
        return i.k((o)this.f);
    }
}

