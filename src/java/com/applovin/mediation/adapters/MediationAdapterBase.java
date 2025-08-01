/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.view.ViewGroup
 *  androidx.lifecycle.Lifecycle
 *  com.applovin.impl.mediation.MaxRewardImpl
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAppOpenAdapter
 *  com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter
 *  com.applovin.mediation.adapter.MaxNativeAdAdapter
 *  com.applovin.mediation.adapter.MaxRewardedAdViewAdapter
 *  com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  com.applovin.sdk.AppLovinSdk
 *  java.io.InputStream
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.URL
 *  java.util.concurrent.Callable
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 */
package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.mediation.MaxRewardImpl;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter;
import com.applovin.mediation.adapter.MaxNativeAdAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdViewAdapter;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinSdk;
import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public abstract class MediationAdapterBase
implements MaxAdapter,
MaxAppOpenAdapter,
MaxInterstitialAdViewAdapter,
MaxNativeAdAdapter,
MaxRewardedAdViewAdapter {
    private boolean alwaysRewardUser;
    private final y mLogger;
    private final o mSdk;
    private final String mTag;
    private final AppLovinSdk mWrappingSdk;
    private MaxReward reward;

    public MediationAdapterBase(AppLovinSdk appLovinSdk) {
        o o2;
        this.mWrappingSdk = appLovinSdk;
        this.mSdk = o2 = appLovinSdk.a();
        this.mLogger = o2.F();
        this.mTag = this.getClass().getSimpleName();
    }

    protected static String mediationTag() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinSdk_");
        stringBuilder.append(AppLovinSdk.VERSION);
        return stringBuilder.toString();
    }

    protected /* varargs */ void checkActivities(Context context, Class<?> ... arrclass) {
    }

    protected /* varargs */ void checkExistence(Class<?> ... arrclass) {
        if (arrclass != null && arrclass.length > 0) {
            for (Class<?> class_ : arrclass) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Found: ");
                stringBuilder.append(class_.getName());
                this.log(stringBuilder.toString());
            }
        }
    }

    protected void configureReward(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        Bundle bundle = maxAdapterResponseParameters.getServerParameters();
        this.alwaysRewardUser = BundleUtils.getBoolean("always_reward_user", maxAdapterResponseParameters.isTesting(), bundle);
        int n2 = BundleUtils.getInt("amount", 0, bundle);
        String string2 = BundleUtils.getString("currency", "", bundle);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Creating reward: ");
        stringBuilder.append(n2);
        stringBuilder.append(" ");
        stringBuilder.append(string2);
        this.log(stringBuilder.toString());
        this.reward = MaxRewardImpl.create((int)n2, (String)string2);
    }

    protected Future<Drawable> createDrawableFuture(final String string2, final Resources resources) {
        return this.getCachingExecutorService().submit((Callable)new Callable<Drawable>(){

            public Drawable call() throws Exception {
                InputStream inputStream = new URL(string2).openStream();
                Bitmap bitmap = BitmapFactory.decodeStream((InputStream)inputStream);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
                inputStream.close();
                return bitmapDrawable;
            }
        });
    }

    protected void d(String string2) {
        if (y.a()) {
            this.mLogger.b(this.mTag, string2);
        }
    }

    protected void e(String string2) {
        if (y.a()) {
            this.mLogger.e(this.mTag, string2);
        }
    }

    protected void e(String string2, Throwable throwable) {
        if (y.a()) {
            this.mLogger.b(this.mTag, string2, throwable);
        }
    }

    protected Context getApplicationContext() {
        return o.au();
    }

    protected ExecutorService getCachingExecutorService() {
        return this.mSdk.G().c();
    }

    protected MaxReward getReward() {
        MaxReward maxReward = this.reward;
        if (maxReward != null) {
            return maxReward;
        }
        return MaxRewardImpl.createDefault();
    }

    String getVersionString(Class class_, String string2) {
        String string3 = w.b((Class)class_, (String)string2);
        if (string3 == null) {
            this.log("Failed to retrieve version string.");
        }
        return string3;
    }

    protected AppLovinSdk getWrappingSdk() {
        return this.mWrappingSdk;
    }

    protected void i(String string2) {
        if (y.a()) {
            this.mLogger.c(this.mTag, string2);
        }
    }

    public boolean isBeta() {
        return false;
    }

    public void loadAppOpenAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("This adapter (");
        stringBuilder.append(this.getAdapterVersion());
        stringBuilder.append(") does not support app open ads.");
        this.d(stringBuilder.toString());
        maxAppOpenAdapterListener.onAppOpenAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    public void loadNativeAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("This adapter (");
        stringBuilder.append(this.getAdapterVersion());
        stringBuilder.append(") does not support native ads.");
        this.d(stringBuilder.toString());
        maxNativeAdAdapterListener.onNativeAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    protected void log(String string2) {
        if (y.a()) {
            this.mLogger.c(this.mTag, string2);
        }
    }

    protected void log(String string2, Throwable throwable) {
        if (y.a()) {
            this.mLogger.b(this.mTag, string2, throwable);
        }
    }

    protected boolean shouldAlwaysRewardUser() {
        return this.alwaysRewardUser;
    }

    public Boolean shouldCollectSignalsOnUiThread() {
        return null;
    }

    public Boolean shouldInitializeOnUiThread() {
        return null;
    }

    public Boolean shouldLoadAdsOnUiThread(MaxAdFormat maxAdFormat) {
        return null;
    }

    public Boolean shouldShowAdsOnUiThread(MaxAdFormat maxAdFormat) {
        return null;
    }

    public void showAppOpenAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("This adapter (");
        stringBuilder.append(this.getAdapterVersion());
        stringBuilder.append(") does not support app open ads.");
        this.d(stringBuilder.toString());
        maxAppOpenAdapterListener.onAppOpenAdDisplayFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("This adapter (");
        stringBuilder.append(this.getAdapterVersion());
        stringBuilder.append(") does not support interstitial ad view ads.");
        this.d(stringBuilder.toString());
        maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("This adapter (");
        stringBuilder.append(this.getAdapterVersion());
        stringBuilder.append(") does not support rewarded ad view ads.");
        this.d(stringBuilder.toString());
        maxRewardedAdapterListener.onRewardedAdDisplayFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    protected void userError(String string2) {
        this.userError(string2, null);
    }

    protected void userError(String string2, Throwable throwable) {
        y.c(this.mTag, string2, throwable);
    }

    protected void w(String string2) {
        if (y.a()) {
            this.mLogger.d(this.mTag, string2);
        }
    }

}

