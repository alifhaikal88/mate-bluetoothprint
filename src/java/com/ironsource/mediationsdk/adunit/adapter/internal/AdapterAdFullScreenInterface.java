/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.adunit.adapter.internal;

import android.app.Activity;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;

public interface AdapterAdFullScreenInterface<Listener extends AdapterAdListener> {
    public boolean isAdAvailable(AdData var1);

    public void loadAd(AdData var1, Activity var2, Listener var3);

    public void showAd(AdData var1, Listener var2);
}

