/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.mediation;

import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.sdk.AppLovinSdkUtils;

public interface MaxAd {
    public String getAdReviewCreativeId();

    public String getAdUnitId();

    public String getAdValue(String var1);

    public String getAdValue(String var1, String var2);

    public String getCreativeId();

    public String getDspId();

    public String getDspName();

    public MaxAdFormat getFormat();

    public MaxNativeAd getNativeAd();

    public String getNetworkName();

    public String getNetworkPlacement();

    public String getPlacement();

    public double getRevenue();

    public String getRevenuePrecision();

    public AppLovinSdkUtils.Size getSize();

    public MaxAdWaterfallInfo getWaterfall();
}

