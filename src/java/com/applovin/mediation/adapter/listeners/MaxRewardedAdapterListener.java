/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.mediation.adapter.listeners.MaxAdapterListener
 *  java.lang.Object
 */
package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;

public interface MaxRewardedAdapterListener
extends MaxAdapterListener {
    public void onRewardedAdClicked();

    public void onRewardedAdClicked(Bundle var1);

    public void onRewardedAdDisplayFailed(MaxAdapterError var1);

    public void onRewardedAdDisplayFailed(MaxAdapterError var1, Bundle var2);

    public void onRewardedAdDisplayed();

    public void onRewardedAdDisplayed(Bundle var1);

    public void onRewardedAdHidden();

    public void onRewardedAdHidden(Bundle var1);

    public void onRewardedAdLoadFailed(MaxAdapterError var1);

    public void onRewardedAdLoaded();

    public void onRewardedAdLoaded(Bundle var1);

    public void onRewardedAdVideoCompleted();

    public void onRewardedAdVideoStarted();

    public void onUserRewarded(MaxReward var1);

    public void onUserRewarded(MaxReward var1, Bundle var2);
}

