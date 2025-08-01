/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.IronSourceSegment
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo
 *  com.ironsource.mediationsdk.adunit.c.d.a
 *  com.ironsource.mediationsdk.adunit.d.a.b
 *  com.ironsource.mediationsdk.adunit.e.c
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.model.Placement
 *  java.lang.String
 */
package com.ironsource.mediationsdk.adunit.c;

import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.c.c;
import com.ironsource.mediationsdk.adunit.c.d.a;
import com.ironsource.mediationsdk.adunit.d.a.b;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;

public abstract class e<Smash extends b<?>>
extends c<Smash, AdapterAdRewardListener>
implements com.ironsource.mediationsdk.adunit.c.b.e {
    public e(com.ironsource.mediationsdk.adunit.c.a.a a2, com.ironsource.mediationsdk.d.c c2, IronSourceSegment ironSourceSegment, boolean bl) {
        super(a2, c2, ironSourceSegment, bl);
    }

    @Override
    public final void a(b<?> b2, Placement placement) {
        IronLog.INTERNAL.verbose(this.a(b2.o()));
        this.q.b(placement, this.b.a(b2.q()));
    }
}

