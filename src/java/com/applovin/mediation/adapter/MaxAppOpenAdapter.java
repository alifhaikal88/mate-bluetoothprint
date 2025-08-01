/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  java.lang.Object
 */
package com.applovin.mediation.adapter;

import android.app.Activity;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

public interface MaxAppOpenAdapter {
    public void loadAppOpenAd(MaxAdapterResponseParameters var1, Activity var2, MaxAppOpenAdapterListener var3);

    public void showAppOpenAd(MaxAdapterResponseParameters var1, Activity var2, MaxAppOpenAdapterListener var3);
}

