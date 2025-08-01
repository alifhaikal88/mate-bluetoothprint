/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdListener
 *  java.lang.Deprecated
 *  java.lang.Object
 */
package com.applovin.mediation;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxReward;

public interface MaxRewardedAdListener
extends MaxAdListener {
    @Deprecated
    public void onRewardedVideoCompleted(MaxAd var1);

    @Deprecated
    public void onRewardedVideoStarted(MaxAd var1);

    public void onUserRewarded(MaxAd var1, MaxReward var2);
}

