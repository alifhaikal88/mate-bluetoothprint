/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.view.View
 *  com.applovin.mediation.adapter.MaxAdapterError
 *  com.applovin.mediation.adapter.listeners.MaxAdapterListener
 *  java.lang.Object
 */
package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import android.view.View;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;

public interface MaxAdViewAdapterListener
extends MaxAdapterListener {
    public void onAdViewAdClicked();

    public void onAdViewAdClicked(Bundle var1);

    public void onAdViewAdCollapsed();

    public void onAdViewAdCollapsed(Bundle var1);

    public void onAdViewAdDisplayFailed(MaxAdapterError var1);

    public void onAdViewAdDisplayFailed(MaxAdapterError var1, Bundle var2);

    public void onAdViewAdDisplayed();

    public void onAdViewAdDisplayed(Bundle var1);

    public void onAdViewAdExpanded();

    public void onAdViewAdExpanded(Bundle var1);

    public void onAdViewAdHidden();

    public void onAdViewAdHidden(Bundle var1);

    public void onAdViewAdLoadFailed(MaxAdapterError var1);

    public void onAdViewAdLoaded(View var1);

    public void onAdViewAdLoaded(View var1, Bundle var2);
}

