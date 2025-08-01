/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.view.ViewGroup
 *  androidx.lifecycle.Lifecycle
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  java.lang.Object
 */
package com.applovin.mediation.adapter;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

public interface MaxRewardedAdViewAdapter {
    public void showRewardedAd(MaxAdapterResponseParameters var1, ViewGroup var2, Lifecycle var3, Activity var4, MaxRewardedAdapterListener var5);
}

