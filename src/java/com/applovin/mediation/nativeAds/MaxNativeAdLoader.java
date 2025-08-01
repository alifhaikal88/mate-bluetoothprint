/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.mediation.nativeAds;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.n;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdk;

public class MaxNativeAdLoader {
    private final MaxNativeAdLoaderImpl a;

    public MaxNativeAdLoader(String string2, Context context) {
        this(string2, AppLovinSdk.getInstance(context), context);
    }

    public MaxNativeAdLoader(String string2, AppLovinSdk appLovinSdk, Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxNativeAdLoader(adUnitId=");
        stringBuilder.append(string2);
        stringBuilder.append(", sdk=");
        stringBuilder.append((Object)appLovinSdk);
        stringBuilder.append(")");
        a.logApiCall("MaxNativeAdLoader", stringBuilder.toString());
        if (string2 != null) {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                if (appLovinSdk != null) {
                    if (context != null) {
                        this.a = new MaxNativeAdLoaderImpl(string2, appLovinSdk.coreSdk);
                        return;
                    }
                    throw new IllegalArgumentException("No context specified");
                }
                throw new IllegalArgumentException("No sdk specified");
            }
            throw new IllegalArgumentException("Empty ad unit ID specified");
        }
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void destroy() {
        this.a.logApiCall("destroy()");
        this.a.destroy();
    }

    public void destroy(MaxAd maxAd) {
        MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("destroy(nativeAd=");
        stringBuilder.append((Object)maxAd);
        stringBuilder.append(")");
        maxNativeAdLoaderImpl.logApiCall(stringBuilder.toString());
        this.a.destroy(maxAd);
    }

    public String getAdUnitId() {
        return this.a.getAdUnitId();
    }

    public String getPlacement() {
        this.a.logApiCall("getPlacement()");
        return this.a.getPlacement();
    }

    public void loadAd() {
        this.loadAd(null);
    }

    public void loadAd(MaxNativeAdView maxNativeAdView) {
        MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("loadAd(adView=");
        stringBuilder.append((Object)maxNativeAdView);
        stringBuilder.append(")");
        maxNativeAdLoaderImpl.logApiCall(stringBuilder.toString());
        this.a.loadAd(maxNativeAdView);
    }

    public boolean render(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("render(adView=");
        stringBuilder.append((Object)maxNativeAdView);
        stringBuilder.append(", ad=");
        stringBuilder.append((Object)maxAd);
        stringBuilder.append(")");
        maxNativeAdLoaderImpl.logApiCall(stringBuilder.toString());
        return this.a.render(maxNativeAdView, maxAd);
    }

    public void setCustomData(String string2) {
        MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setCustomData(value=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        maxNativeAdLoaderImpl.logApiCall(stringBuilder.toString());
        this.a.setCustomData(string2);
    }

    public void setExtraParameter(String string2, String string3) {
        MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setExtraParameter(key=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        maxNativeAdLoaderImpl.logApiCall(stringBuilder.toString());
        this.a.setExtraParameter(string2, string3);
    }

    public void setLocalExtraParameter(String string2, Object object) {
        MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setLocalExtraParameter(key=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(object);
        stringBuilder.append(")");
        maxNativeAdLoaderImpl.logApiCall(stringBuilder.toString());
        this.a.setLocalExtraParameter(string2, object);
    }

    public void setNativeAdListener(MaxNativeAdListener maxNativeAdListener) {
        MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setNativeAdListener(listener=");
        stringBuilder.append((Object)maxNativeAdListener);
        stringBuilder.append(")");
        maxNativeAdLoaderImpl.logApiCall(stringBuilder.toString());
        this.a.setNativeAdListener(maxNativeAdListener);
    }

    public void setPlacement(String string2) {
        MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setPlacement(placement=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        maxNativeAdLoaderImpl.logApiCall(stringBuilder.toString());
        this.a.setPlacement(string2);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setRevenueListener(listener=");
        stringBuilder.append((Object)maxAdRevenueListener);
        stringBuilder.append(")");
        maxNativeAdLoaderImpl.logApiCall(stringBuilder.toString());
        this.a.setRevenueListener(maxAdRevenueListener);
    }
}

