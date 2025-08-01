/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  java.lang.Object
 */
package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;

public interface MaxAppOpenAdapterListener
extends MaxAdapterListener {
    public void onAppOpenAdClicked();

    public void onAppOpenAdClicked(Bundle var1);

    public void onAppOpenAdDisplayFailed(MaxAdapterError var1);

    public void onAppOpenAdDisplayFailed(MaxAdapterError var1, Bundle var2);

    public void onAppOpenAdDisplayed();

    public void onAppOpenAdDisplayed(Bundle var1);

    public void onAppOpenAdHidden();

    public void onAppOpenAdHidden(Bundle var1);

    public void onAppOpenAdLoadFailed(MaxAdapterError var1);

    public void onAppOpenAdLoaded();

    public void onAppOpenAdLoaded(Bundle var1);
}

