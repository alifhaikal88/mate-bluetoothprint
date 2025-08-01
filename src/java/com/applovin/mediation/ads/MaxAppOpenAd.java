/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  com.applovin.impl.mediation.ads.MaxFullscreenAdImpl
 *  com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$a
 *  com.applovin.impl.mediation.ads.a
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxAdRequestListener
 *  com.applovin.mediation.MaxAdRevenueListener
 *  com.applovin.sdk.AppLovinSdk
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.mediation.ads;

import android.app.Activity;
import android.content.Context;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.w;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;

public class MaxAppOpenAd {
    private final MaxFullscreenAdImpl a;

    public MaxAppOpenAd(String string, Context context) {
        this(string, AppLovinSdk.getInstance((Context)context));
    }

    public MaxAppOpenAd(String string, AppLovinSdk appLovinSdk) {
        MaxFullscreenAdImpl maxFullscreenAdImpl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxAppOpenAd(adUnitId=");
        stringBuilder.append(string);
        stringBuilder.append(", sdk=");
        stringBuilder.append((Object)appLovinSdk);
        stringBuilder.append(")");
        a.logApiCall((String)"MaxAppOpenAd", (String)stringBuilder.toString());
        this.a = maxFullscreenAdImpl = new MaxFullscreenAdImpl(string.trim(), MaxAdFormat.APP_OPEN, null, "MaxAppOpenAd", appLovinSdk.a());
    }

    public void destroy() {
        this.a.logApiCall("destroy()");
        this.a.destroy();
    }

    public String getAdUnitId() {
        return this.a.getAdUnitId();
    }

    public boolean isReady() {
        boolean bl = this.a.isReady();
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isReady() ");
        stringBuilder.append(bl);
        stringBuilder.append(" for ad unit id ");
        stringBuilder.append(this.a.getAdUnitId());
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        return bl;
    }

    public void loadAd() {
        this.a.logApiCall("loadAd()");
        this.a.loadAd(null);
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAdReviewListener(listener=");
        stringBuilder.append((Object)maxAdReviewListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExtraParameter(String string, String string2) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setExtraParameter(key=");
        stringBuilder.append(string);
        stringBuilder.append(", value=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.a.setExtraParameter(string, string2);
    }

    public void setListener(MaxAdListener maxAdListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setListener(listener=");
        stringBuilder.append((Object)maxAdListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.a.setListener(maxAdListener);
    }

    public void setLocalExtraParameter(String string, Object object) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setLocalExtraParameter(key=");
        stringBuilder.append(string);
        stringBuilder.append(", value=");
        stringBuilder.append(object);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.a.setLocalExtraParameter(string, object);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setRequestListener(listener=");
        stringBuilder.append((Object)maxAdRequestListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setRevenueListener(listener=");
        stringBuilder.append((Object)maxAdRevenueListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.a.setRevenueListener(maxAdRevenueListener);
    }

    public void showAd() {
        this.showAd(null);
    }

    public void showAd(String string) {
        this.showAd(string, null);
    }

    public void showAd(String string, String string2) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("showAd(placement=");
        stringBuilder.append(string);
        stringBuilder.append(", customData=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        w.a(string2, "MaxAppOpenAd");
        this.a.showAd(string, string2, null);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append((Object)this.a);
        return stringBuilder.toString();
    }
}

