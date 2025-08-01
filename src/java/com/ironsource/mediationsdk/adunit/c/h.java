/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.IronSourceSegment
 *  com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter
 *  com.ironsource.mediationsdk.adunit.c.a.e
 *  com.ironsource.mediationsdk.adunit.c.c.a
 *  com.ironsource.mediationsdk.adunit.c.c.a$a
 *  com.ironsource.mediationsdk.adunit.c.d.a
 *  com.ironsource.mediationsdk.adunit.c.d.f
 *  com.ironsource.mediationsdk.adunit.d.a.c
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.q
 *  java.lang.String
 *  java.util.List
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.c;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.c.c.a;
import com.ironsource.mediationsdk.adunit.c.d.f;
import com.ironsource.mediationsdk.adunit.c.e;
import com.ironsource.mediationsdk.d.c;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.q;
import java.util.List;
import org.json.JSONObject;

public final class h
extends e<com.ironsource.mediationsdk.adunit.d.e> {
    public h(List<NetworkSettings> list, q q2, String string, boolean bl, c c2, IronSourceSegment ironSourceSegment, boolean bl2) {
        super((com.ironsource.mediationsdk.adunit.c.a.a)new com.ironsource.mediationsdk.adunit.c.a.e(string, list, q2, bl), c2, ironSourceSegment, bl2);
    }

    protected final /* synthetic */ com.ironsource.mediationsdk.adunit.d.a.c a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int n2, String string) {
        com.ironsource.mediationsdk.adunit.d.a a2 = new com.ironsource.mediationsdk.adunit.d.a(IronSource.AD_UNIT.REWARDED_VIDEO, this.l.b(), n2, this.h, string, this.f, this.g, networkSettings, this.l.e());
        return new com.ironsource.mediationsdk.adunit.d.e(a2, baseAdAdapter, this);
    }

    protected final JSONObject a(NetworkSettings networkSettings) {
        return networkSettings.getRewardedVideoSettings();
    }

    protected final com.ironsource.mediationsdk.adunit.c.d.a b() {
        return new f();
    }

    protected final String e() {
        return "OPW_RV";
    }

    protected final String f() {
        return "RV";
    }

    protected final boolean p() {
        return this.l.h().a == a.a.a;
    }
}

