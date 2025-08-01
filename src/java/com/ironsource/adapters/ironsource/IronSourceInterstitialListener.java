/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.ironsource.adapters.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.sdk.j.c;
import org.json.JSONObject;

public class IronSourceInterstitialListener
implements c {
    public final String AD_VISIBLE_EVENT_NAME = "impressions";
    private final String mDemandSourceName;
    private final InterstitialSmashListener mListener;

    IronSourceInterstitialListener(InterstitialSmashListener interstitialSmashListener, String string) {
        this.mDemandSourceName = string;
        this.mListener = interstitialSmashListener;
    }

    @Override
    public void onInterstitialAdRewarded(String string, int n2) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" interstitialListener demandSourceId=");
        stringBuilder.append(string);
        stringBuilder.append(" amount=");
        stringBuilder.append(n2);
        ironLog.verbose(stringBuilder.toString());
    }

    @Override
    public void onInterstitialClick() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" interstitialListener");
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onInterstitialAdClicked();
    }

    @Override
    public void onInterstitialClose() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" interstitialListener");
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onInterstitialAdClosed();
    }

    @Override
    public void onInterstitialEventNotificationReceived(String string, JSONObject jSONObject) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            IronLog ironLog = IronLog.ADAPTER_CALLBACK;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.mDemandSourceName);
            stringBuilder.append(" interstitialListener eventName = ");
            stringBuilder.append(string);
            ironLog.verbose(stringBuilder.toString());
            if ("impressions".equals((Object)string)) {
                this.mListener.onInterstitialAdVisible();
            }
        }
    }

    @Override
    public void onInterstitialInitFailed(String string) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" interstitialListener");
        ironLog.verbose(stringBuilder.toString());
    }

    @Override
    public void onInterstitialInitSuccess() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" interstitialListener");
        ironLog.verbose(stringBuilder.toString());
    }

    @Override
    public void onInterstitialLoadFailed(String string) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" interstitialListener ");
        stringBuilder.append(string);
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError(string));
    }

    @Override
    public void onInterstitialLoadSuccess() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" interstitialListener");
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onInterstitialAdReady();
    }

    @Override
    public void onInterstitialOpen() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" interstitialListener");
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onInterstitialAdOpened();
    }

    @Override
    public void onInterstitialShowFailed(String string) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" interstitialListener ");
        stringBuilder.append(string);
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onInterstitialAdShowFailed(ErrorBuilder.buildShowFailedError("Interstitial", string));
    }

    @Override
    public void onInterstitialShowSuccess() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" interstitialListener");
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onInterstitialAdShowSucceeded();
    }
}

