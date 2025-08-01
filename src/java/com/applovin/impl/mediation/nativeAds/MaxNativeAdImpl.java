/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.applovin.impl.mediation.ads.b
 *  java.lang.Object
 *  java.util.List
 */
package com.applovin.impl.mediation.nativeAds;

import android.view.View;
import com.applovin.impl.mediation.ads.b;
import java.util.List;

public class MaxNativeAdImpl {
    private b adViewTracker;
    private List<View> clickableViews;

    public b getAdViewTracker() {
        return this.adViewTracker;
    }

    public List<View> getClickableViews() {
        return this.clickableViews;
    }

    public void setAdViewTracker(b b2) {
        this.adViewTracker = b2;
    }

    public void setClickableViews(List<View> list) {
        this.clickableViews = list;
    }
}

