/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.mediation.adapters;

import android.os.Bundle;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.h;
import com.applovin.impl.sdk.ad.i;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapters.AppLovinMediationAdapter;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;

public class AppLovinAdapterInterstitialListener
implements h,
i,
AppLovinAdClickListener {
    private final MaxInterstitialAdapterListener listener;
    private final AppLovinMediationAdapter parentAdapter;

    public AppLovinAdapterInterstitialListener(AppLovinMediationAdapter appLovinMediationAdapter, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        this.parentAdapter = appLovinMediationAdapter;
        this.listener = maxInterstitialAdapterListener;
    }

    @Override
    public void adClicked(AppLovinAd appLovinAd) {
        this.parentAdapter.log("Interstitial ad clicked");
        this.listener.onInterstitialAdClicked(AppLovinMediationAdapter.getExtraInfo(appLovinAd));
    }

    @Override
    public void adDisplayed(AppLovinAd appLovinAd) {
        this.parentAdapter.log("Interstitial ad shown");
        this.listener.onInterstitialAdDisplayed();
    }

    @Override
    public void adHidden(AppLovinAd appLovinAd) {
        this.parentAdapter.log("Interstitial ad hidden");
        this.listener.onInterstitialAdHidden(AppLovinMediationAdapter.getExtraInfo(appLovinAd));
    }

    @Override
    public void adReceived(AppLovinAd appLovinAd) {
        this.parentAdapter.log("Interstitial ad loaded");
        this.parentAdapter.loadedInterstitialAd = appLovinAd;
        this.listener.onInterstitialAdLoaded();
    }

    @Override
    public void failedToReceiveAd(int n2) {
        this.failedToReceiveAdV2(new AppLovinError(n2, ""));
    }

    @Override
    public void failedToReceiveAdV2(AppLovinError appLovinError) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Interstitial ad failed to load with error: ");
        stringBuilder.append((Object)appLovinError);
        appLovinMediationAdapter.log(stringBuilder.toString());
        this.listener.onInterstitialAdLoadFailed(AppLovinMediationAdapter.toMaxError(appLovinError));
    }

    @Override
    public void onAdDisplayFailed(String string2) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Interstitial ad failed to display with error: ");
        stringBuilder.append(string2);
        appLovinMediationAdapter.log(stringBuilder.toString());
        MaxAdapterError maxAdapterError = new MaxAdapterError(-5200, string2);
        this.listener.onInterstitialAdDisplayFailed(maxAdapterError);
    }
}

