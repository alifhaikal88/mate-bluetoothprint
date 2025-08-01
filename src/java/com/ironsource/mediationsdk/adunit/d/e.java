/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter
 *  com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener
 *  com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener
 *  com.ironsource.mediationsdk.adunit.d.a.b
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.a
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.d;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.adunit.d.a;
import com.ironsource.mediationsdk.adunit.d.a.b;
import com.ironsource.mediationsdk.model.NetworkSettings;
import org.json.JSONObject;

public final class e
extends b<com.ironsource.mediationsdk.adunit.c.b.e>
implements RewardedVideoAdListener {
    public e(a a2, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, com.ironsource.mediationsdk.adunit.c.b.e e2) {
        super(a2, baseAdAdapter, new com.ironsource.mediationsdk.model.a(a2.c, a2.c.getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), e2);
    }
}

