/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.adunit.adapter.AdapterDebugInterface
 *  com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface
 *  com.ironsource.mediationsdk.adunit.adapter.internal.AdapterConsentInterface
 *  com.ironsource.mediationsdk.adunit.adapter.internal.AdapterMetaDataInterface
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.ironsource.mediationsdk.adunit.adapter;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.AdapterDebugInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterConsentInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterMetaDataInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;

public abstract class BaseAdapter
implements AdapterDebugInterface,
AdapterBaseInterface,
AdapterConsentInterface,
AdapterMetaDataInterface,
AdapterSettingsInterface {
    @Override
    public LoadWhileShowSupportState getLoadWhileShowSupportedState(NetworkSettings networkSettings) {
        return LoadWhileShowSupportState.NONE;
    }

    @Override
    public boolean isUsingActivityBeforeImpression(IronSource.AD_UNIT aD_UNIT) {
        return true;
    }

    public void setAdapterDebug(boolean bl) {
    }

    public void setConsent(boolean bl) {
    }

    public void setMetaData(String string, List<String> list) {
    }
}

