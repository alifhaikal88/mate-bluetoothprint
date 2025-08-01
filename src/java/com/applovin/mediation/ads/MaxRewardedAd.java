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
 *  com.applovin.sdk.AppLovinSdk
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.HashMap
 *  java.util.Map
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
import com.applovin.impl.sdk.utils.w;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

public class MaxRewardedAd
implements MaxFullscreenAdImpl.a {
    private static final Map<String, MaxRewardedAd> a = new HashMap();
    private static final Object b = new Object();
    private static WeakReference<Activity> c = new WeakReference(null);
    private final MaxFullscreenAdImpl d;

    private MaxRewardedAd(String string2, AppLovinSdk appLovinSdk) {
        MaxFullscreenAdImpl maxFullscreenAdImpl;
        this.d = maxFullscreenAdImpl = new MaxFullscreenAdImpl(string2.trim(), MaxAdFormat.REWARDED, (MaxFullscreenAdImpl.a)this, "MaxRewardedAd", appLovinSdk.a());
    }

    public static MaxRewardedAd getInstance(String string2, Activity activity) {
        return MaxRewardedAd.getInstance(string2, AppLovinSdk.getInstance((Context)activity), activity);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static MaxRewardedAd getInstance(String string2, AppLovinSdk appLovinSdk, Activity activity) {
        Object object;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getInstance(adUnitId=");
        stringBuilder.append(string2);
        stringBuilder.append(", sdk=");
        stringBuilder.append((Object)appLovinSdk);
        stringBuilder.append(", activity=");
        stringBuilder.append((Object)activity);
        stringBuilder.append(")");
        a.logApiCall((String)"MaxRewardedAd", (String)stringBuilder.toString());
        if (string2 == null) {
            throw new IllegalArgumentException("No ad unit ID specified");
        }
        if (TextUtils.isEmpty((CharSequence)string2)) {
            throw new IllegalArgumentException("Empty ad unit ID specified");
        }
        if (activity == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        MaxRewardedAd.updateActivity(activity);
        Object object2 = object = b;
        synchronized (object2) {
            Map<String, MaxRewardedAd> map = a;
            MaxRewardedAd maxRewardedAd = (MaxRewardedAd)map.get((Object)string2);
            if (maxRewardedAd != null) {
                return maxRewardedAd;
            }
            MaxRewardedAd maxRewardedAd2 = new MaxRewardedAd(string2, appLovinSdk);
            map.put((Object)string2, (Object)maxRewardedAd2);
            return maxRewardedAd2;
        }
    }

    public static void updateActivity(Activity activity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("updateActivity(activity=");
        stringBuilder.append((Object)activity);
        stringBuilder.append(")");
        a.logApiCall((String)"MaxRewardedAd", (String)stringBuilder.toString());
        if (activity != null) {
            c = new WeakReference((Object)activity);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void destroy() {
        Object object;
        this.d.logApiCall("destroy()");
        Object object2 = object = b;
        synchronized (object2) {
            a.remove((Object)this.d.getAdUnitId());
        }
        this.d.destroy();
    }

    public Activity getActivity() {
        this.d.logApiCall("getActivity()");
        return (Activity)c.get();
    }

    public String getAdUnitId() {
        return this.d.getAdUnitId();
    }

    public boolean isReady() {
        boolean bl = this.d.isReady();
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isReady() ");
        stringBuilder.append(bl);
        stringBuilder.append(" for ad unit id ");
        stringBuilder.append(this.d.getAdUnitId());
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        return bl;
    }

    public void loadAd() {
        this.d.logApiCall("loadAd()");
        this.d.loadAd(this.getActivity());
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAdReviewListener(listener=");
        stringBuilder.append((Object)maxAdReviewListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.d.setAdReviewListener(maxAdReviewListener);
    }

    public void setExtraParameter(String string2, String string3) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setExtraParameter(key=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.d.setExtraParameter(string2, string3);
    }

    public void setListener(MaxRewardedAdListener maxRewardedAdListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setListener(listener=");
        stringBuilder.append((Object)maxRewardedAdListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.d.setListener((MaxAdListener)maxRewardedAdListener);
    }

    public void setLocalExtraParameter(String string2, Object object) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setLocalExtraParameter(key=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(object);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.d.setLocalExtraParameter(string2, object);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setRequestListener(listener=");
        stringBuilder.append((Object)maxAdRequestListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.d.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setRevenueListener(listener=");
        stringBuilder.append((Object)maxAdRevenueListener);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        this.d.setRevenueListener(maxAdRevenueListener);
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
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("showAd(placement=");
        stringBuilder.append(string2);
        stringBuilder.append(", customData=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        maxFullscreenAdImpl.logApiCall(stringBuilder.toString());
        w.a(string3, "MaxRewardedAd");
        this.d.showAd(string2, string3, this.getActivity());
    }

    public void showAd(String string2, String string3, ViewGroup viewGroup, Lifecycle lifecycle) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.d;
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
        this.d.showAd(string2, string3, viewGroup, lifecycle, this.getActivity());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append((Object)this.d);
        return stringBuilder.toString();
    }
}

