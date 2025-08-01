/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.e.n;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class m
extends n {
    private final List<String> b;

    public m(List<String> list, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        super(d.a(m.a(list)), appLovinAdLoadListener, "TaskFetchMultizoneAd", o2);
        this.b = Collections.unmodifiableList(list);
    }

    private static String a(List<String> list) {
        if (list != null && !list.isEmpty()) {
            return (String)list.get(0);
        }
        throw new IllegalArgumentException("No zone identifiers specified");
    }

    @Override
    protected Map<String, String> a() {
        HashMap hashMap = new HashMap(1);
        List<String> list = this.b;
        hashMap.put((Object)"zone_ids", (Object)CollectionUtils.implode(list, list.size()));
        return hashMap;
    }

    @Override
    protected b h() {
        return b.d;
    }
}

