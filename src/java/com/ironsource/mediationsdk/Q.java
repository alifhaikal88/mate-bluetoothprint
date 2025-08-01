/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 */
package com.ironsource.mediationsdk;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.P;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.u;
import java.util.HashMap;
import java.util.Map;

public final class q {
    private static final q a = new q();
    private final Map<String, Long> b = new HashMap();
    private final Map<String, Boolean> c = new HashMap();
    private int d;
    private int e;
    private int f;

    private q() {
    }

    public static q a() {
        Class<q> class_ = q.class;
        synchronized (q.class) {
            q q2 = a;
            // ** MonitorExit[var2] (shouldn't be in output)
            return q2;
        }
    }

    private void b(IronSource.AD_UNIT aD_UNIT, IronSourceError ironSourceError, boolean bl) {
        this.b.put((Object)aD_UNIT.toString(), (Object)System.currentTimeMillis());
        if (aD_UNIT == IronSource.AD_UNIT.REWARDED_VIDEO) {
            P.a().a(ironSourceError);
            return;
        }
        if (aD_UNIT == IronSource.AD_UNIT.INTERSTITIAL) {
            u.a().a(ironSourceError);
            return;
        }
        if (aD_UNIT == IronSource.AD_UNIT.BANNER) {
            l.a().a(ironSourceError, bl);
            return;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("ad unit not supported - ");
        stringBuilder.append((Object)aD_UNIT);
        ironLog.warning(stringBuilder.toString());
    }

    public final void a(IronSource.AD_UNIT aD_UNIT, int n2) {
        if (aD_UNIT == IronSource.AD_UNIT.REWARDED_VIDEO) {
            this.e = n2;
            return;
        }
        if (aD_UNIT == IronSource.AD_UNIT.INTERSTITIAL) {
            this.d = n2;
            return;
        }
        if (aD_UNIT == IronSource.AD_UNIT.BANNER) {
            this.f = n2;
            return;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("ad unit not supported - ");
        stringBuilder.append((Object)aD_UNIT);
        ironLog.warning(stringBuilder.toString());
    }

    public final void a(IronSource.AD_UNIT aD_UNIT, IronSourceError ironSourceError) {
        q q2 = this;
        synchronized (q2) {
            this.a(aD_UNIT, ironSourceError, false);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(IronSource.AD_UNIT aD_UNIT, IronSourceError ironSourceError, boolean bl) {
        q q2 = this;
        synchronized (q2) {
            int n2;
            boolean bl2 = this.a(aD_UNIT);
            if (bl2) {
                return;
            }
            String string = aD_UNIT.toString();
            if (!this.b.containsKey((Object)string)) {
                this.b(aD_UNIT, ironSourceError, bl);
                return;
            }
            if (aD_UNIT == IronSource.AD_UNIT.REWARDED_VIDEO) {
                n2 = this.e;
            } else if (aD_UNIT == IronSource.AD_UNIT.INTERSTITIAL) {
                n2 = this.d;
            } else if (aD_UNIT == IronSource.AD_UNIT.BANNER) {
                n2 = this.f;
            } else {
                IronLog ironLog = IronLog.INTERNAL;
                StringBuilder stringBuilder = new StringBuilder("ad unit not supported - ");
                stringBuilder.append((Object)aD_UNIT);
                ironLog.warning(stringBuilder.toString());
                n2 = 0;
            }
            long l2 = 1000L * (long)n2;
            long l3 = System.currentTimeMillis() - (Long)this.b.get((Object)string);
            if (l3 > l2) {
                this.b(aD_UNIT, ironSourceError, bl);
                return;
            }
            this.c.put((Object)string, (Object)Boolean.TRUE);
            long l4 = l2 - l3;
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("delaying callback by ");
            stringBuilder.append(l4);
            ironLog.verbose(stringBuilder.toString());
            IronSourceThreadManager ironSourceThreadManager = IronSourceThreadManager.INSTANCE;
            Runnable runnable = new Runnable(this, aD_UNIT, ironSourceError, bl, string){
                private /* synthetic */ IronSource.AD_UNIT a;
                private /* synthetic */ IronSourceError b;
                private /* synthetic */ boolean c;
                private /* synthetic */ String d;
                private /* synthetic */ q e;
                {
                    this.e = q2;
                    this.a = aD_UNIT;
                    this.b = ironSourceError;
                    this.c = bl;
                    this.d = string;
                }

                public final void run() {
                    IronLog.INTERNAL.verbose("onAdLoadFailed - invokeCallback after delaying");
                    this.e.b(this.a, this.b, this.c);
                    this.e.c.put((Object)this.d, (Object)Boolean.FALSE);
                }
            };
            ironSourceThreadManager.postOnUiThreadTask(runnable, l4);
            return;
        }
    }

    public final boolean a(IronSource.AD_UNIT aD_UNIT) {
        q q2 = this;
        synchronized (q2) {
            block4 : {
                boolean bl = this.c.containsKey((Object)aD_UNIT.toString());
                if (bl) break block4;
                return false;
            }
            boolean bl = (Boolean)this.c.get((Object)aD_UNIT.toString());
            return bl;
        }
    }

}

