/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.adunit.adapter.listener;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;

public interface BannerAdListener
extends AdapterAdViewListener {
    public void onAdLoadSuccess(View var1, FrameLayout.LayoutParams var2);
}

