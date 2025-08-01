/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  java.lang.Object
 */
package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;

public interface MaxRewardedInterstitialAdapterListener
extends MaxAdapterListener {
    public void onRewardedInterstitialAdClicked();

    public void onRewardedInterstitialAdClicked(Bundle var1);

    public void onRewardedInterstitialAdDisplayFailed(MaxAdapterError var1);

    public void onRewardedInterstitialAdDisplayFailed(MaxAdapterError var1, Bundle var2);

    public void onRewardedInterstitialAdDisplayed();

    public void onRewardedInterstitialAdDisplayed(Bundle var1);

    public void onRewardedInterstitialAdHidden();

    public void onRewardedInterstitialAdHidden(Bundle var1);

    public void onRewardedInterstitialAdLoadFailed(MaxAdapterError var1);

    public void onRewardedInterstitialAdLoaded();

    public void onRewardedInterstitialAdLoaded(Bundle var1);

    public void onRewardedInterstitialAdVideoCompleted();

    public void onRewardedInterstitialAdVideoStarted();

    public void onUserRewarded(MaxReward var1);

    public void onUserRewarded(MaxReward var1, Bundle var2);
}

