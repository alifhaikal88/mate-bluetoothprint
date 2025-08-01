/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.entity.CampaignUnit
 *  com.mbridge.msdk.out.Frame
 *  java.lang.String
 *  java.util.List
 */
package com.mbridge.msdk.interstitial.d;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.interstitial.d.c;
import com.mbridge.msdk.out.Frame;
import java.util.List;

public abstract class b
extends c {
    public abstract void a(int var1, String var2);

    public abstract void a(CampaignUnit var1);

    @Override
    public final void a(List<Frame> list) {
    }

    @Override
    public final void a(List<com.mbridge.msdk.foundation.same.net.c.b> list, CampaignUnit campaignUnit) {
        this.a(campaignUnit);
    }

    @Override
    public final void b(int n2, String string) {
        this.a(n2, string);
    }
}

