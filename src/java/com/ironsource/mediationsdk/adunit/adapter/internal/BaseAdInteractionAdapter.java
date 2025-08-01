/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
 *  com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface
 *  com.ironsource.mediationsdk.model.NetworkSettings
 */
package com.ironsource.mediationsdk.adunit.adapter.internal;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.model.NetworkSettings;

public abstract class BaseAdInteractionAdapter<NetworkAdapter extends AdapterBaseInterface, Listener extends AdapterAdInteractionListener>
extends BaseAdAdapter<NetworkAdapter, Listener>
implements AdapterAdFullScreenInterface<Listener> {
    public BaseAdInteractionAdapter(IronSource.AD_UNIT aD_UNIT, NetworkSettings networkSettings) {
        super(aD_UNIT, networkSettings);
    }
}

