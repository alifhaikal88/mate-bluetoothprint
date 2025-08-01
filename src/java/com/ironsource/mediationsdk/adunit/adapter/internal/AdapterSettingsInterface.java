/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.LoadWhileShowSupportState
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.adunit.adapter.internal;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.model.NetworkSettings;

public interface AdapterSettingsInterface {
    public LoadWhileShowSupportState getLoadWhileShowSupportedState(NetworkSettings var1);

    public boolean isUsingActivityBeforeImpression(IronSource.AD_UNIT var1);
}

