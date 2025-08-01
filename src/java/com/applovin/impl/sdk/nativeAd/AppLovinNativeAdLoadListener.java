/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.applovin.impl.sdk.nativeAd;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;

public interface AppLovinNativeAdLoadListener {
    public void onNativeAdLoadFailed(AppLovinError var1);

    public void onNativeAdLoaded(AppLovinNativeAd var1);
}

