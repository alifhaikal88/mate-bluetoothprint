/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  com.ironsource.mediationsdk.IronSourceSegment
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo
 *  com.ironsource.mediationsdk.adunit.b.a
 *  com.ironsource.mediationsdk.adunit.b.d
 *  com.ironsource.mediationsdk.adunit.c.c.a
 *  com.ironsource.mediationsdk.adunit.c.c.a$a
 *  com.ironsource.mediationsdk.adunit.c.d
 *  com.ironsource.mediationsdk.adunit.c.d$a
 *  com.ironsource.mediationsdk.adunit.c.d.a
 *  com.ironsource.mediationsdk.adunit.d.a.a
 *  com.ironsource.mediationsdk.adunit.d.a.c
 *  com.ironsource.mediationsdk.adunit.e.c
 *  com.ironsource.mediationsdk.h
 *  com.ironsource.mediationsdk.h$a
 *  com.ironsource.mediationsdk.impressionData.ImpressionData
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.r
 *  com.ironsource.mediationsdk.utils.ErrorBuilder
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  com.ironsource.mediationsdk.utils.j
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.ironsource.mediationsdk.adunit.c;

import android.app.Activity;
import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.c.b.b;
import com.ironsource.mediationsdk.adunit.c.c.a;
import com.ironsource.mediationsdk.adunit.c.d;
import com.ironsource.mediationsdk.adunit.e.f;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.r;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.j;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class c<Smash extends com.ironsource.mediationsdk.adunit.d.a.a<?>, Listener extends AdapterAdInteractionListener>
extends d<Smash, Listener>
implements b {
    protected c(com.ironsource.mediationsdk.adunit.c.a.a a2, com.ironsource.mediationsdk.d.c c2, IronSourceSegment ironSourceSegment, boolean bl) {
        super(a2, c2, ironSourceSegment, bl);
    }

    private static String a(List<Smash> list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (com.ironsource.mediationsdk.adunit.d.a.a a2 : list) {
            if (a2.j() == null) continue;
            stringBuilder.append(a2.n());
            stringBuilder.append(":");
            stringBuilder.append((Object)a2.j());
            stringBuilder.append(",");
        }
        return stringBuilder.toString();
    }

    private void a(Smash Smash, List<Smash> list) {
        for (com.ironsource.mediationsdk.adunit.d.a.a a2 : list) {
            if (Smash != null && a2 == Smash) {
                Smash.a(true);
                return;
            }
            a2.a(false);
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(a2.o());
            stringBuilder.append(" - not ready to show");
            ironLog.verbose(this.a(stringBuilder.toString()));
        }
    }

    private void a(IronSourceError ironSourceError, String string) {
        this.p.f.a(this.n(), ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), string);
        this.n.a();
        this.q.a(ironSourceError, this.b.a(this.b.b));
        if (this.l.h().b()) {
            this.a(false, false);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(Activity var1_1, Placement var2_2) {
        block20 : {
            var3_3 = IronLog.INTERNAL;
            var4_4 = new StringBuilder("state = ");
            var4_4.append((Object)this.m);
            var3_3.verbose(this.a(var4_4.toString()));
            var24_6 = var6_5 = this.r;
            // MONITORENTER : var24_6
            this.i = var2_2;
            this.p.f.a(var1_1, this.n());
            var8_7 = this.m;
            var9_8 = d.a.f;
            var10_9 = null;
            if (var8_7 == var9_8) {
                var11_10 = this.l.a();
                if (var11_10 == IronSource.AD_UNIT.REWARDED_VIDEO) {
                    var12_11 = 1022;
                } else if (var11_10 == IronSource.AD_UNIT.INTERSTITIAL) {
                    var12_11 = 1036;
                } else {
                    var17_12 = IronLog.INTERNAL;
                    var18_13 = new StringBuilder("ad unit not supported - ");
                    var18_13.append((Object)var11_10);
                    var17_12.warning(var18_13.toString());
                    var12_11 = 510;
                }
                var13_14 = new IronSourceError(var12_11, "can't show ad while an ad is already showing");
            } else if (this.m != d.a.e) {
                var13_14 = new IronSourceError(509, "show called while no ads are available");
            } else if (var2_2 == null) {
                var13_14 = new IronSourceError(com.ironsource.mediationsdk.adunit.a.a.b(this.l.a()), "empty default placement");
            } else if (j.a((Context)ContextProvider.getInstance().getApplicationContext(), (String)var2_2.getPlacementName(), (IronSource.AD_UNIT)this.l.a())) {
                var20_15 = new StringBuilder("placement ");
                var20_15.append(var2_2.getPlacementName());
                var20_15.append(" is capped");
                var23_16 = var20_15.toString();
                var13_14 = new IronSourceError(com.ironsource.mediationsdk.adunit.a.a.f(this.l.a()), var23_16);
            } else {
                var13_14 = null;
            }
            if (var13_14 == null) break block20;
            IronLog.API.error(this.a(var13_14.getErrorMessage()));
            var14_17 = "";
            ** GOTO lbl56
        }
        var16_18 = this.b.a();
        var10_9 = (com.ironsource.mediationsdk.adunit.d.a.a)new f<Smash>(this.l).b(var16_18, (Map<String, com.ironsource.mediationsdk.adunit.a.a>)this.c);
        this.a((Smash)var10_9, f.a(var16_18, (Map<String, ? extends com.ironsource.mediationsdk.adunit.a.a>)this.c));
        if (var10_9 != null) {
            this.a(d.a.f);
            this.i((com.ironsource.mediationsdk.adunit.d.a.c)var10_9);
        } else {
            var13_14 = ErrorBuilder.buildNoAdsToShowError((String)this.l.a().toString());
            var14_17 = c.a(var16_18);
lbl56: // 2 sources:
            this.a(var13_14, var14_17);
        }
        // MONITOREXIT : var24_6
        if (var10_9 == null) return;
        var15_19 = this.i;
        {
            catch (Throwable var7_20) {}
            {
                // MONITOREXIT : var24_6
                throw var7_20;
            }
        }
        if (this.l.h().b()) {
            this.o.a();
        }
        var10_9.a(var1_1, var15_19);
    }

    @Override
    public final void a(com.ironsource.mediationsdk.adunit.d.a.a<?> a2) {
        IronLog.INTERNAL.verbose(this.a(a2.o()));
        this.q.b(this.b.a(a2.q()));
    }

    @Override
    public final void a(IronSourceError ironSourceError, com.ironsource.mediationsdk.adunit.d.a.a<?> a2) {
        com.ironsource.mediationsdk.adunit.a.a a3;
        if (this.l.m() && (a3 = (com.ironsource.mediationsdk.adunit.a.a)this.c.get((Object)a2.n())) != null) {
            this.b.a(this.b.b, a3.a(this.n()));
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(a2.o());
        stringBuilder.append(" - error = ");
        stringBuilder.append((Object)ironSourceError);
        ironLog.verbose(this.a(stringBuilder.toString()));
        this.d.put((Object)a2.n(), (Object)h.a.d);
        this.a(d.a.b);
        this.a(ironSourceError, "");
    }

    @Override
    public final void b(com.ironsource.mediationsdk.adunit.d.a.a<?> a2) {
        IronLog.INTERNAL.verbose(this.a(a2.o()));
        if (this.m == d.a.f) {
            this.a(d.a.b);
        }
        com.ironsource.mediationsdk.adunit.c.a a3 = this.n;
        if (a3.a.a == a$a.c) {
            IronLog.INTERNAL.verbose();
            a3.a(a3.a.b);
        }
        this.q.g(this.b.a(a2.q()));
    }

    @Override
    public final void c(com.ironsource.mediationsdk.adunit.d.a.a<?> a2) {
        IronLog.INTERNAL.verbose(this.a(a2.o()));
        this.q.a();
    }

    protected final boolean c() {
        return false;
    }

    @Override
    public final void d(com.ironsource.mediationsdk.adunit.d.a.a<?> a2) {
        IronLog.INTERNAL.verbose(this.a(a2.o()));
        this.q.b();
    }

    public final boolean g() {
        if (!this.j()) {
            return false;
        }
        if (this.j && !IronSourceUtils.isNetworkConnected((Context)ContextProvider.getInstance().getApplicationContext())) {
            return false;
        }
        Iterator iterator = this.b.a().iterator();
        while (iterator.hasNext()) {
            if (!((com.ironsource.mediationsdk.adunit.d.a.a)iterator.next()).b_()) continue;
            return true;
        }
        return false;
    }

    @Override
    public final String h() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.m == d.a.e) {
            for (com.ironsource.mediationsdk.adunit.d.a.a a2 : this.b.a()) {
                if (!a2.g()) continue;
                stringBuilder.append(a2.n());
                stringBuilder.append(";");
            }
        }
        return stringBuilder.toString();
    }
}

