/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 */
package com.applovin.mediation.adapters;

import android.os.Bundle;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.h;
import com.applovin.impl.sdk.ad.i;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener;
import com.applovin.mediation.adapters.AppLovinMediationAdapter;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import java.util.Map;

public class AppLovinAdapterRewardedInterstitialListener
implements h,
i,
AppLovinAdClickListener,
AppLovinAdRewardListener,
AppLovinAdVideoPlaybackListener {
    private boolean hasGrantedReward;
    private final MaxRewardedInterstitialAdapterListener listener;
    private final AppLovinMediationAdapter parentAdapter;

    public AppLovinAdapterRewardedInterstitialListener(AppLovinMediationAdapter appLovinMediationAdapter, MaxRewardedInterstitialAdapterListener maxRewardedInterstitialAdapterListener) {
        this.parentAdapter = appLovinMediationAdapter;
        this.listener = maxRewardedInterstitialAdapterListener;
    }

    @Override
    public void adClicked(AppLovinAd appLovinAd) {
        this.parentAdapter.log("Rewarded interstitial ad clicked");
        this.listener.onRewardedInterstitialAdClicked(AppLovinMediationAdapter.getExtraInfo(appLovinAd));
    }

    @Override
    public void adDisplayed(AppLovinAd appLovinAd) {
        this.parentAdapter.log("Rewarded interstitial ad shown");
        this.listener.onRewardedInterstitialAdDisplayed();
    }

    @Override
    public void adHidden(AppLovinAd appLovinAd) {
        if (this.hasGrantedReward || this.parentAdapter.shouldAlwaysRewardUser()) {
            MaxReward maxReward = this.parentAdapter.getReward();
            AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded interstitial rewarded user with reward: ");
            stringBuilder.append((Object)maxReward);
            appLovinMediationAdapter.log(stringBuilder.toString());
            this.listener.onUserRewarded(maxReward);
        }
        this.parentAdapter.log("Rewarded interstitial ad hidden");
        this.listener.onRewardedInterstitialAdHidden(AppLovinMediationAdapter.getExtraInfo(appLovinAd));
    }

    @Override
    public void adReceived(AppLovinAd appLovinAd) {
        this.parentAdapter.log("Rewarded interstitial ad loaded");
        this.parentAdapter.loadedRewardedInterstitialAd = appLovinAd;
        this.listener.onRewardedInterstitialAdLoaded();
    }

    @Override
    public void failedToReceiveAd(int n2) {
        this.failedToReceiveAdV2(new AppLovinError(n2, ""));
    }

    @Override
    public void failedToReceiveAdV2(AppLovinError appLovinError) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Rewarded interstitial ad failed to load with error: ");
        stringBuilder.append((Object)appLovinError);
        appLovinMediationAdapter.log(stringBuilder.toString());
        this.listener.onRewardedInterstitialAdLoadFailed(AppLovinMediationAdapter.toMaxError(appLovinError));
    }

    @Override
    public void onAdDisplayFailed(String string) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Rewarded interstitial ad failed to display with error: ");
        stringBuilder.append(string);
        appLovinMediationAdapter.log(stringBuilder.toString());
        MaxAdapterError maxAdapterError = new MaxAdapterError(-5200, string);
        this.listener.onRewardedInterstitialAdDisplayFailed(maxAdapterError);
    }

    @Override
    public void userOverQuota(AppLovinAd appLovinAd, Map<String, String> map) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("User is over quota: ");
        stringBuilder.append(map);
        appLovinMediationAdapter.log(stringBuilder.toString());
    }

    @Override
    public void userRewardRejected(AppLovinAd appLovinAd, Map<String, String> map) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Reward rejected: ");
        stringBuilder.append(map);
        appLovinMediationAdapter.log(stringBuilder.toString());
    }

    @Override
    public void userRewardVerified(AppLovinAd appLovinAd, Map<String, String> map) {
        this.parentAdapter.log("Reward verified");
    }

    @Override
    public void validationRequestFailed(AppLovinAd appLovinAd, int n2) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Reward validation request failed with code: ");
        stringBuilder.append(n2);
        appLovinMediationAdapter.log(stringBuilder.toString());
    }

    @Override
    public void videoPlaybackBegan(AppLovinAd appLovinAd) {
        this.parentAdapter.log("Rewarded interstitial ad video started");
        this.listener.onRewardedInterstitialAdVideoStarted();
    }

    @Override
    public void videoPlaybackEnded(AppLovinAd appLovinAd, double d2, boolean bl) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Rewarded interstitial ad video ended at ");
        stringBuilder.append(d2);
        stringBuilder.append("% and is fully watched: ");
        stringBuilder.append(bl);
        appLovinMediationAdapter.log(stringBuilder.toString());
        this.hasGrantedReward = bl;
        this.listener.onRewardedInterstitialAdVideoCompleted();
    }
}

