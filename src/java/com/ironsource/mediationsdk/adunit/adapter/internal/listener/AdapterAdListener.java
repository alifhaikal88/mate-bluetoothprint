/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType
 *  java.lang.Object
 *  java.lang.String
 */
package com.ironsource.mediationsdk.adunit.adapter.internal.listener;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;

public interface AdapterAdListener {
    public void onAdClicked();

    public void onAdLoadFailed(AdapterErrorType var1, int var2, String var3);

    public void onAdLoadSuccess();

    public void onAdOpened();
}

