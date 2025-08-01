/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.IronSourceSegment
 *  com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter
 *  com.ironsource.mediationsdk.adunit.c.a.c
 *  com.ironsource.mediationsdk.adunit.c.d.a
 *  com.ironsource.mediationsdk.adunit.c.d.d
 *  com.ironsource.mediationsdk.adunit.d.a.c
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.h
 *  java.lang.String
 *  java.util.List
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.c;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.c.a.c;
import com.ironsource.mediationsdk.adunit.c.b.b;
import com.ironsource.mediationsdk.adunit.c.d.a;
import com.ironsource.mediationsdk.adunit.c.d.d;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.h;
import java.util.List;
import org.json.JSONObject;

public final class f
extends com.ironsource.mediationsdk.adunit.c.c<com.ironsource.mediationsdk.adunit.d.c, AdapterAdInteractionListener> {
    public f(List<NetworkSettings> list, h h2, String string, com.ironsource.mediationsdk.d.c c2, IronSourceSegment ironSourceSegment, boolean bl) {
        super((com.ironsource.mediationsdk.adunit.c.a.a)new c(string, list, h2), c2, ironSourceSegment, bl);
    }

    protected final /* synthetic */ com.ironsource.mediationsdk.adunit.d.a.c a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int n2, String string) {
        com.ironsource.mediationsdk.adunit.d.a a2 = new com.ironsource.mediationsdk.adunit.d.a(IronSource.AD_UNIT.INTERSTITIAL, this.l.b(), n2, this.h, string, this.f, this.g, networkSettings, this.l.e());
        return new com.ironsource.mediationsdk.adunit.d.c(a2, baseAdAdapter, this);
    }

    protected final JSONObject a(NetworkSettings networkSettings) {
        return networkSettings.getInterstitialSettings();
    }

    protected final a b() {
        return new d();
    }

    protected final String e() {
        return "OPW_IS";
    }

    protected final String f() {
        return "IS";
    }
}

