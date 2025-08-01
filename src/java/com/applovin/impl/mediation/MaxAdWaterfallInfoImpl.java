/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdWaterfallInfo
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.applovin.impl.mediation;

import com.applovin.impl.mediation.a.a;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import java.util.List;

public class MaxAdWaterfallInfoImpl
implements MaxAdWaterfallInfo {
    private final a a;
    private final String b;
    private final String c;
    private final List<MaxNetworkResponseInfo> d;
    private final long e;

    public MaxAdWaterfallInfoImpl(a a2, long l2, List<MaxNetworkResponseInfo> list) {
        this(a2, a2.y(), a2.z(), l2, list);
    }

    public MaxAdWaterfallInfoImpl(a a2, String string2, String string3, long l2, List<MaxNetworkResponseInfo> list) {
        this.a = a2;
        this.b = string2;
        this.c = string3;
        this.d = list;
        this.e = l2;
    }

    public long getLatencyMillis() {
        return this.e;
    }

    public MaxAd getLoadedAd() {
        return this.a;
    }

    public String getName() {
        return this.b;
    }

    public List<MaxNetworkResponseInfo> getNetworkResponses() {
        return this.d;
    }

    public String getTestName() {
        return this.c;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxAdWaterfallInfo{name=");
        stringBuilder.append(this.b);
        stringBuilder.append(", testName=");
        stringBuilder.append(this.c);
        stringBuilder.append(", networkResponses=");
        stringBuilder.append(this.d);
        stringBuilder.append(", latencyMillis=");
        stringBuilder.append(this.e);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

