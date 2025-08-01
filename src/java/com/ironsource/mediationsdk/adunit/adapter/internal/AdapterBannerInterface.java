/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.ironsource.mediationsdk.ISBannerSize
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.adunit.adapter.internal;

import android.app.Activity;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;

public interface AdapterBannerInterface<Listener extends AdapterAdListener> {
    public void destroyAd(AdData var1);

    public void loadAd(AdData var1, Activity var2, ISBannerSize var3, Listener var4);
}

