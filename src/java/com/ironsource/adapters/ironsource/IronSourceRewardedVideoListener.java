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
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.sdk.j.c;
import org.json.JSONObject;

public class IronSourceRewardedVideoListener
implements c {
    public final String AD_VISIBLE_EVENT_NAME = "impressions";
    private final String mDemandSourceName;
    boolean mIsRvDemandOnly;
    RewardedVideoSmashListener mListener;

    IronSourceRewardedVideoListener(RewardedVideoSmashListener rewardedVideoSmashListener, String string, boolean bl) {
        this.mDemandSourceName = string;
        this.mListener = rewardedVideoSmashListener;
        this.mIsRvDemandOnly = bl;
    }

    @Override
    public void onInterstitialAdRewarded(String string, int n2) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" rewardedVideoListener demandSourceId=");
        stringBuilder.append(string);
        stringBuilder.append(" amount=");
        stringBuilder.append(n2);
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onRewardedVideoAdRewarded();
    }

    @Override
    public void onInterstitialClick() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" rewardedVideoListener");
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onRewardedVideoAdClicked();
    }

    @Override
    public void onInterstitialClose() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" rewardedVideoListener");
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onRewardedVideoAdClosed();
    }

    @Override
    public void onInterstitialEventNotificationReceived(String string, JSONObject jSONObject) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            IronLog ironLog = IronLog.ADAPTER_CALLBACK;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.mDemandSourceName);
            stringBuilder.append(" rewardedVideoListener eventName = ");
            stringBuilder.append(string);
            ironLog.verbose(stringBuilder.toString());
            if ("impressions".equals((Object)string)) {
                this.mListener.onRewardedVideoAdVisible();
            }
        }
    }

    @Override
    public void onInterstitialInitFailed(String string) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" rewardedVideoListener");
        ironLog.verbose(stringBuilder.toString());
    }

    @Override
    public void onInterstitialInitSuccess() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" rewardedVideoListener");
        ironLog.verbose(stringBuilder.toString());
    }

    @Override
    public void onInterstitialLoadFailed(String string) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" rewardedVideoListener ");
        stringBuilder.append(string);
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onRewardedVideoLoadFailed(ErrorBuilder.buildLoadFailedError(string));
        if (!this.mIsRvDemandOnly) {
            this.mListener.onRewardedVideoAvailabilityChanged(false);
        }
    }

    @Override
    public void onInterstitialLoadSuccess() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" rewardedVideoListener");
        ironLog.verbose(stringBuilder.toString());
        if (this.mIsRvDemandOnly) {
            this.mListener.onRewardedVideoLoadSuccess();
            return;
        }
        this.mListener.onRewardedVideoAvailabilityChanged(true);
    }

    @Override
    public void onInterstitialOpen() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" rewardedVideoListener");
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onRewardedVideoAdOpened();
    }

    @Override
    public void onInterstitialShowFailed(String string) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append("rewardedVideoListener ");
        stringBuilder.append(string);
        ironLog.verbose(stringBuilder.toString());
        this.mListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildShowFailedError("Rewarded Video", string));
    }

    @Override
    public void onInterstitialShowSuccess() {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mDemandSourceName);
        stringBuilder.append(" rewardedVideoListener");
        ironLog.verbose(stringBuilder.toString());
    }
}

