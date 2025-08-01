/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.ironsource.mediationsdk.adunit.adapter.internal.listener;

import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;

public interface AdapterAdInteractionListener
extends AdapterAdListener {
    public void onAdClosed();

    public void onAdEnded();

    public void onAdShowFailed(int var1, String var2);

    public void onAdShowSuccess();

    public void onAdStarted();

    public void onAdVisible();
}

