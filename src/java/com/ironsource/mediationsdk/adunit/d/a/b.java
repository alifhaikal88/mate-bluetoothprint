/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.adunit.b.a
 *  com.ironsource.mediationsdk.adunit.b.d
 *  com.ironsource.mediationsdk.adunit.b.j
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.model.a
 *  com.ironsource.mediationsdk.utils.d
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Set
 */
package com.ironsource.mediationsdk.adunit.d.a;

import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.b.d;
import com.ironsource.mediationsdk.adunit.b.j;
import com.ironsource.mediationsdk.adunit.c.b.c;
import com.ironsource.mediationsdk.adunit.c.b.e;
import com.ironsource.mediationsdk.adunit.d.a.a;
import com.ironsource.mediationsdk.adunit.d.a.c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.z;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class b<Listener extends e>
extends a<Listener>
implements AdapterAdRewardListener {
    private com.ironsource.mediationsdk.utils.d a;

    public b(com.ironsource.mediationsdk.adunit.d.a a2, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, com.ironsource.mediationsdk.model.a a3, Listener Listener) {
        super(a2, baseAdAdapter, a3, Listener);
    }

    @Override
    public void onAdClosed() {
        this.a = new com.ironsource.mediationsdk.utils.d();
        super.onAdClosed();
    }

    @Override
    public void onAdOpened() {
        this.a = null;
        super.onAdOpened();
    }

    @Override
    public void onAdRewarded() {
        if (this.h != null) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("placement name = ");
            stringBuilder.append(this.x());
            ironLog.verbose(this.b(stringBuilder.toString()));
            if (this.f != null) {
                HashMap hashMap = new HashMap();
                if (z.a().j != null) {
                    for (String string : z.a().j.keySet()) {
                        StringBuilder stringBuilder2 = new StringBuilder("custom_");
                        stringBuilder2.append(string);
                        hashMap.put((Object)stringBuilder2.toString(), z.a().j.get((Object)string));
                    }
                }
                long l2 = System.currentTimeMillis();
                String string = IronSourceUtils.getTransId(l2, this.n());
                long l3 = com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.a);
                this.f.f.a(this.x(), this.h.getRewardName(), this.h.getRewardAmount(), l2, string, l3, (Map)hashMap, z.a().i);
            }
            ((e)this.d).a(this, this.h);
            return;
        }
        IronLog.INTERNAL.verbose(this.b("placement is null "));
        if (this.f != null) {
            j j2 = this.f.g;
            StringBuilder stringBuilder = new StringBuilder("mCurrentPlacement is null state = ");
            stringBuilder.append((Object)this.g);
            j2.n(stringBuilder.toString());
        }
    }
}

