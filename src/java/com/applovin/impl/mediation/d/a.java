/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.mediation.ads.a
 *  com.applovin.impl.mediation.ads.a$a
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxAdRequestListener
 *  com.applovin.mediation.MaxAdRevenueListener
 *  com.applovin.mediation.MaxAdViewAdListener
 *  com.applovin.mediation.MaxError
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.mediation.d;

import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.utils.o;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;

public class a
implements a.a,
MaxAdListener,
MaxAdRevenueListener,
MaxAdViewAdListener,
MaxRewardedAdListener {
    private final a.a a;

    public a(a.a a2) {
        this.a = a2;
    }

    public void onAdClicked(MaxAd maxAd) {
        o.d((MaxAdListener)this.a, maxAd);
    }

    public void onAdCollapsed(MaxAd maxAd) {
        o.h((MaxAdListener)this.a, maxAd);
    }

    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        o.a((MaxAdListener)this.a, maxAd, maxError);
    }

    public void onAdDisplayed(MaxAd maxAd) {
        o.b((MaxAdListener)this.a, maxAd);
    }

    public void onAdExpanded(MaxAd maxAd) {
        o.g((MaxAdListener)this.a, maxAd);
    }

    public void onAdHidden(MaxAd maxAd) {
        o.c((MaxAdListener)this.a, maxAd);
    }

    public void onAdLoadFailed(String string2, MaxError maxError) {
        o.a((MaxAdListener)this.a, string2, maxError);
    }

    public void onAdLoaded(MaxAd maxAd) {
        o.a((MaxAdListener)this.a, maxAd);
    }

    public void onAdRequestStarted(String string2) {
        o.a((MaxAdRequestListener)this.a, string2);
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        o.a((MaxAdRevenueListener)this.a, maxAd);
    }

    @Override
    public void onRewardedVideoCompleted(MaxAd maxAd) {
        o.f((MaxAdListener)this.a, maxAd);
    }

    @Override
    public void onRewardedVideoStarted(MaxAd maxAd) {
        o.e((MaxAdListener)this.a, maxAd);
    }

    @Override
    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        o.a((MaxAdListener)this.a, maxAd, maxReward);
    }
}

