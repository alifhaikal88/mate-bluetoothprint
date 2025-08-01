/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.adunit.adapter.internal;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.c;
import com.ironsource.mediationsdk.model.NetworkSettings;

public abstract class BaseAdAdapter<NetworkAdapter extends AdapterBaseInterface, Listener> {
    private final IronSource.AD_UNIT mAdUnit;
    protected final NetworkSettings mNetworkSettings;

    public BaseAdAdapter(IronSource.AD_UNIT aD_UNIT, NetworkSettings networkSettings) {
        this.mAdUnit = aD_UNIT;
        this.mNetworkSettings = networkSettings;
    }

    public NetworkAdapter getNetworkAdapter() {
        AdapterBaseInterface adapterBaseInterface = c.a().a(this.mNetworkSettings, this.mAdUnit);
        if (adapterBaseInterface != null) {
            return (NetworkAdapter)adapterBaseInterface;
        }
        return null;
    }

    protected NetworkSettings getNetworkSettings() {
        return this.mNetworkSettings;
    }

    public void releaseMemory() {
    }
}

