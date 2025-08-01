/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.ViewGroup
 *  androidx.lifecycle.Lifecycle
 *  com.applovin.impl.mediation.ads.MaxFullscreenAdImpl
 *  com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$a
 *  com.applovin.impl.mediation.ads.a
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxAdRequestListener
 *  com.applovin.mediation.MaxAdRevenueListener
 *  com.applovin.mediation.MaxRewardedAdListener
 *  com.applovin.sdk.AppLovinSdk
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 */
package com.applovin.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.o;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.WeakReference;

public class MaxRewardedInterstitialAd
implements MaxFullscreenAdImpl.a {
    private static WeakReference<Activity> a = new WeakReference(null);
    private final MaxFullscreenAdImpl b;

    public MaxRewardedInterstitialAd(String string2, Activity activity) {
        this(string2, AppLovinSdk.getInstance((Context)activity), activity);
    }

    public MaxRewardedInterstitialAd(String string2, AppLovinSdk appLovinSdk, Activity activity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxRewardedInterstitialAd(adUnitId=");
        stringBuilder.append(string2);
        stringBuilder.append(", sdk=");
        stringBuilder.append((Object)appLovinSdk);
        stringBuilder.append(", activity=");
        stringBuilder.append((Object)activity);
        stringBuilder.append(")");
        a.logApiCall((String)"MaxRewardedInterstitialAd", (String)stringBuilder.toString());
        if (string2 != null) {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                if (activity != null) {
                    if (appLovinSdk != null) {
                        MaxFullscreenAdImpl maxFullscreenAdImpl;
                        a = new WeakReference((Object)activity);
                        this.b = maxFullscreenAdImpl = new MaxFullscreenAdImpl(string2, MaxAdFormat.REWARDED_INTERSTITIAL, (MaxFullscreenAdImpl.a)this, "MaxRewardedInterstitialAd", appLovinSdk.a());
                        return;
                    }
                    throw new IllegalArgumentException("No sdk specified");
                }
                throw new IllegalArgumentException("No activity specified");
            }
            throw new IllegalArgumentException("Empty ad unit ID specified");
        }
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void destroy() {
        this.b.logApiCall("destroy()");
        this.b.destroy();
    }

    public Activity getActivity() {
        this.b.logApiCall("getActivity()");
        return (Activity)a.get();
    }

    public boolean isReady() {
        boolean bl = this.b.isReady();
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isReady() ");
        stringBuilder.append(bl);
        stringBuilder.append(" for ad unit id ");
        stringBuilder.append(this.b.getAdUnitId());
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        return bl;
    }

    public void loadAd() {
        this.b.logApiCall("loadAd()");
        this.b.loadAd(this.getActivity());
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAdReviewListener(listener=");
        stringBuilder.append((Object)maxAdReviewListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.b.setAdReviewListener(maxAdReviewListener);
    }

    public void setExtraParameter(String string2, String string3) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setExtraParameter(key=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.b.setExtraParameter(string2, string3);
    }

    public void setListener(MaxRewardedAdListener maxRewardedAdListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setListener(listener=");
        stringBuilder.append((Object)maxRewardedAdListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.b.setListener((MaxAdListener)maxRewardedAdListener);
    }

    public void setLocalExtraParameter(String string2, Object object) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setLocalExtraParameter(key=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(object);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.b.setLocalExtraParameter(string2, object);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setRequestListener(listener=");
        stringBuilder.append((Object)maxAdRequestListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.b.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setRevenueListener(listener=");
        stringBuilder.append((Object)maxAdRevenueListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.b.setRevenueListener(maxAdRevenueListener);
    }

    public void showAd() {
        this.showAd(null);
    }

    public void showAd(ViewGroup viewGroup, Lifecycle lifecycle) {
        this.showAd(null, viewGroup, lifecycle);
    }

    public void showAd(String string2) {
        this.showAd(string2, null);
    }

    public void showAd(String string2, ViewGroup viewGroup, Lifecycle lifecycle) {
        this.showAd(string2, null, viewGroup, lifecycle);
    }

    public void showAd(String string2, String string3) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("showAd(placement=");
        stringBuilder.append(string2);
        stringBuilder.append(", customData=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.b.showAd(string2, string3, this.getActivity());
    }

    public void showAd(String string2, String string3, ViewGroup viewGroup, Lifecycle lifecycle) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("showAd(placement=");
        stringBuilder.append(string2);
        stringBuilder.append(", customData=");
        stringBuilder.append(string3);
        stringBuilder.append(", containerView=");
        stringBuilder.append((Object)viewGroup);
        stringBuilder.append(", lifecycle=");
        stringBuilder.append((Object)lifecycle);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.b.showAd(string2, string3, viewGroup, lifecycle, this.getActivity());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append((Object)this.b);
        return stringBuilder.toString();
    }
}

