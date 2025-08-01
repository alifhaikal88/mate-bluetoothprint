/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.events.b
 *  com.ironsource.mediationsdk.events.b$a
 *  com.ironsource.mediationsdk.services.a
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Set
 */
package com.ironsource.mediationsdk.events;

import com.ironsource.environment.c.a;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.events.b;
import com.ironsource.mediationsdk.services.MediationServices;
import java.util.Set;

public final class e
extends b {
    private static e x;
    private String y;
    private final com.ironsource.mediationsdk.services.a z = MediationServices.getProvider().getSessionDepthService();

    private e() {
        this.s = "ironbeast";
        this.r = 2;
        this.t = "IS";
        this.y = "";
    }

    public static e d() {
        Class<e> class_ = e.class;
        synchronized (e.class) {
            if (x == null) {
                e e2;
                x = e2 = new e();
                e2.a();
            }
            e e3 = x;
            // ** MonitorExit[var3] (shouldn't be in output)
            return e3;
        }
    }

    protected final void c() {
        this.u.add((Object)2001);
        this.u.add((Object)2002);
        this.u.add((Object)2003);
        this.u.add((Object)2004);
        this.u.add((Object)2200);
        this.u.add((Object)2213);
        this.u.add((Object)2211);
        this.u.add((Object)2212);
        this.u.add((Object)3001);
        this.u.add((Object)3111);
        this.u.add((Object)3011);
        this.u.add((Object)3201);
        this.u.add((Object)3116);
        this.u.add((Object)3002);
        this.u.add((Object)3012);
        this.u.add((Object)3005);
        this.u.add((Object)3300);
        this.u.add((Object)3015);
        this.u.add((Object)3301);
        this.u.add((Object)3007);
        this.u.add((Object)3017);
        this.u.add((Object)3009);
        this.u.add((Object)4001);
        this.u.add((Object)4111);
        this.u.add((Object)4002);
        this.u.add((Object)4005);
        this.u.add((Object)4300);
        this.u.add((Object)4009);
    }

    protected final boolean c(a a2) {
        return false;
    }

    protected final String d(int n2) {
        return this.y;
    }

    protected final boolean d(a a2) {
        int n2 = a2.a();
        return n2 == 2004 || n2 == 2005 || n2 == 2204 || n2 == 2301 || n2 == 2300 || n2 == 3009 || n2 == 3502 || n2 == 3501 || n2 == 4005 || n2 == 4009 || n2 == 4502 || n2 == 4501;
        {
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected final int e(a a2) {
        com.ironsource.mediationsdk.services.a a3;
        IronSource.AD_UNIT aD_UNIT;
        int n2 = b.a((int)a2.a(), null);
        if (n2 == b.a.f.g) {
            a3 = this.z;
            aD_UNIT = IronSource.AD_UNIT.BANNER;
            do {
                return a3.a(aD_UNIT);
                break;
            } while (true);
        }
        if (n2 == b.a.e.g) {
            a3 = this.z;
            aD_UNIT = IronSource.AD_UNIT.NATIVE_AD;
            return a3.a(aD_UNIT);
        }
        a3 = this.z;
        aD_UNIT = IronSource.AD_UNIT.INTERSTITIAL;
        return a3.a(aD_UNIT);
    }
}

