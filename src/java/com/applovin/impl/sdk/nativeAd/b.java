/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.ad.d
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.applovin.impl.sdk.nativeAd;

import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.nativeAd.c;
import com.applovin.impl.sdk.o;
import java.util.HashMap;
import java.util.Map;

public class b
extends c {
    private final com.applovin.impl.sdk.ad.c b;

    public b(com.applovin.impl.sdk.ad.c c2, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, o o2) {
        super(d.a((String)"adtoken_zone"), "TaskFetchNativeTokenAd", appLovinNativeAdLoadListener, o2);
        this.b = c2;
    }

    protected Map<String, String> a() {
        HashMap hashMap = new HashMap(2);
        hashMap.put((Object)"adtoken", (Object)this.b.a());
        hashMap.put((Object)"adtoken_prefix", (Object)this.b.c());
        return hashMap;
    }
}

