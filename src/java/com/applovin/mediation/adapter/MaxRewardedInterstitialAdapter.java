/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  java.lang.Object
 */
package com.applovin.mediation.adapter;

import android.app.Activity;
import com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

public interface MaxRewardedInterstitialAdapter {
    public void loadRewardedInterstitialAd(MaxAdapterResponseParameters var1, Activity var2, MaxRewardedInterstitialAdapterListener var3);

    public void showRewardedInterstitialAd(MaxAdapterResponseParameters var1, Activity var2, MaxRewardedInterstitialAdapterListener var3);
}

