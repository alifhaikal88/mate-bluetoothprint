/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.adunit.adapter.internal.listener;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;

public interface AdapterAdViewListener
extends AdapterAdListener {
    public void onAdLeftApplication();

    public void onAdLoadSuccess(View var1, FrameLayout.LayoutParams var2);

    public void onAdScreenDismissed();

    public void onAdScreenPresented();
}

