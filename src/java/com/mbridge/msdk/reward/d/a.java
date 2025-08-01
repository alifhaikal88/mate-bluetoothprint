/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.entity.CampaignUnit
 *  com.mbridge.msdk.out.Frame
 *  com.mbridge.msdk.reward.d.c
 *  java.lang.String
 *  java.util.List
 */
package com.mbridge.msdk.reward.d;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.c.b;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.reward.d.c;
import java.util.List;

public abstract class a
extends c {
    public abstract void a(int var1, String var2, int var3);

    public abstract void a(CampaignUnit var1);

    public final void a(List<Frame> list) {
    }

    public final void a(List<b> list, CampaignUnit campaignUnit) {
        this.a(campaignUnit);
    }

    public final void b(int n2, String string, int n3) {
        this.a(n2, string, n3);
    }
}

