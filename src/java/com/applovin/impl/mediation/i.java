/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdWaterfallInfo
 *  com.applovin.mediation.nativeAds.MaxNativeAd
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.impl.mediation;

import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.a.a;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.List;

public class i
implements MaxAd {
    private final String a;
    private final MaxAdFormat b;
    private final String c;

    public i(String string2, MaxAdFormat maxAdFormat, String string3) {
        this.a = string2;
        this.b = maxAdFormat;
        this.c = string3;
    }

    public String getAdReviewCreativeId() {
        return null;
    }

    public String getAdUnitId() {
        return this.a;
    }

    public String getAdValue(String string2) {
        return null;
    }

    public String getAdValue(String string2, String string3) {
        return null;
    }

    public String getCreativeId() {
        return null;
    }

    public String getDspId() {
        return null;
    }

    public String getDspName() {
        return null;
    }

    public MaxAdFormat getFormat() {
        return this.b;
    }

    public MaxNativeAd getNativeAd() {
        return null;
    }

    public String getNetworkName() {
        return "";
    }

    public String getNetworkPlacement() {
        return null;
    }

    public String getPlacement() {
        return this.c;
    }

    public long getRequestLatencyMillis() {
        return 0L;
    }

    public double getRevenue() {
        return 0.0;
    }

    public String getRevenuePrecision() {
        return "undefined";
    }

    public AppLovinSdkUtils.Size getSize() {
        return this.getFormat().getSize();
    }

    public MaxAdWaterfallInfo getWaterfall() {
        MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = new MaxAdWaterfallInfoImpl(null, "", "", 0L, (List<MaxNetworkResponseInfo>)new ArrayList());
        return maxAdWaterfallInfoImpl;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxAd{adUnitId=");
        stringBuilder.append(this.a);
        stringBuilder.append(", format=");
        stringBuilder.append((Object)this.b);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

