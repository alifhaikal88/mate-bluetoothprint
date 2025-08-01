/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter
 *  com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
 *  com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener
 *  com.ironsource.mediationsdk.adunit.d.a.a
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.a
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.d;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.c.b.b;
import com.ironsource.mediationsdk.adunit.d.a.a;
import com.ironsource.mediationsdk.model.NetworkSettings;
import org.json.JSONObject;

public final class c
extends a<b>
implements InterstitialAdListener {
    public c(com.ironsource.mediationsdk.adunit.d.a a2, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, b b2) {
        super(a2, baseAdAdapter, new com.ironsource.mediationsdk.model.a(a2.c, a2.c.getInterstitialSettings(), IronSource.AD_UNIT.INTERSTITIAL), b2);
    }
}

