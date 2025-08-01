/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.ad.c;
import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.e.n;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashMap;
import java.util.Map;

public class o
extends n {
    private final c b;

    public o(c c2, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.o o2) {
        super(d.a("adtoken_zone"), appLovinAdLoadListener, "TaskFetchTokenAd", o2);
        this.b = c2;
    }

    @Override
    protected Map<String, String> a() {
        HashMap hashMap = new HashMap(2);
        hashMap.put((Object)"adtoken", (Object)this.b.a());
        hashMap.put((Object)"adtoken_prefix", (Object)this.b.c());
        return hashMap;
    }

    @Override
    protected b h() {
        return b.e;
    }
}

