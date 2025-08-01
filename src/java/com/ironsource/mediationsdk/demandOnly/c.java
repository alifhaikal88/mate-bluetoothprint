/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.AbstractAdapter
 *  com.ironsource.mediationsdk.c
 *  com.ironsource.mediationsdk.demandOnly.e
 *  com.ironsource.mediationsdk.f
 *  com.ironsource.mediationsdk.g
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.d
 *  com.ironsource.mediationsdk.utils.ErrorBuilder
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  com.ironsource.mediationsdk.utils.c
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.a;
import com.ironsource.mediationsdk.demandOnly.d;
import com.ironsource.mediationsdk.demandOnly.e;
import com.ironsource.mediationsdk.f;
import com.ironsource.mediationsdk.g;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public final class c {
    public ConcurrentHashMap<String, d> a = new ConcurrentHashMap();
    public e b;

    public c(List<NetworkSettings> list, com.ironsource.mediationsdk.model.d d2, String string2, String string3, e e2) {
        String string4 = IronSourceUtils.getSessionId();
        boolean bl = d2.j;
        this.b = e2;
        f f2 = new f(new g(d2.i, bl, string4));
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.getProviderTypeForReflection().equalsIgnoreCase("IronSource")) {
                AbstractAdapter abstractAdapter = com.ironsource.mediationsdk.c.a().a(networkSettings, networkSettings.getBannerSettings(), true, false);
                if (abstractAdapter == null) continue;
                d d3 = new d(string2, string3, networkSettings, d2.c, abstractAdapter, f2);
                d3.a(bl);
                this.a.put((Object)d3.g(), (Object)d3);
                continue;
            }
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("cannot load ");
            stringBuilder.append(networkSettings.getProviderTypeForReflection());
            ironLog.error(stringBuilder.toString());
        }
    }

    public final void a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String string2) {
        d d2 = (d)this.a.get((Object)string2);
        if (d2 == null) {
            this.b.a(3503, string2);
            IronSourceError ironSourceError = ErrorBuilder.buildNonExistentInstanceError((String)"Banner");
            IronLog.API.error(ironSourceError.getErrorMessage());
            iSDemandOnlyBannerLayout.getListener().a(string2, ironSourceError);
            return;
        }
        d2.a(iSDemandOnlyBannerLayout);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2) {
        c c2 = this;
        synchronized (c2) {
            d d2 = (d)this.a.get((Object)string2);
            if (d2 == null) {
                this.b.a(3507, string2);
                IronSourceError ironSourceError = ErrorBuilder.buildNonExistentInstanceError((String)"Banner");
                IronLog.API.error(ironSourceError.getErrorMessage());
                return;
            }
            d2.a();
            return;
        }
    }
}

