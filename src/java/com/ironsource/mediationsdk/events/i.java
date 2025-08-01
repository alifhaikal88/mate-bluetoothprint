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

public final class i
extends b {
    private static i x;
    private String y;
    private final com.ironsource.mediationsdk.services.a z = MediationServices.getProvider().getSessionDepthService();

    private i() {
        this.s = "outcome";
        this.r = 3;
        this.t = "RV";
        this.y = "";
    }

    public static i d() {
        Class<i> class_ = i.class;
        synchronized (i.class) {
            if (x == null) {
                i i2;
                x = i2 = new i();
                i2.a();
            }
            i i3 = x;
            // ** MonitorExit[var3] (shouldn't be in output)
            return i3;
        }
    }

    protected final void c() {
        this.u.add((Object)1000);
        this.u.add((Object)1001);
        this.u.add((Object)1002);
        this.u.add((Object)1003);
        this.u.add((Object)1200);
        this.u.add((Object)1209);
        this.u.add((Object)1210);
        this.u.add((Object)1211);
        this.u.add((Object)1212);
        this.u.add((Object)1213);
        this.u.add((Object)1220);
    }

    protected final boolean c(a a2) {
        return a2.a() == 305;
    }

    protected final String d(int n2) {
        if (n2 != 15 && (n2 < 300 || n2 >= 400)) {
            return "";
        }
        return this.y;
    }

    protected final boolean d(a a2) {
        int n2 = a2.a();
        return n2 == 14 || n2 == 514 || n2 == 305 || n2 == 1003 || n2 == 1005 || n2 == 1203 || n2 == 1010 || n2 == 1301 || n2 == 1302;
        {
        }
    }

    protected final int e(a a2) {
        boolean bl = b.a((int)a2.a(), null) == b.a.b.g;
        com.ironsource.mediationsdk.services.a a3 = this.z;
        IronSource.AD_UNIT aD_UNIT = bl ? IronSource.AD_UNIT.OFFERWALL : IronSource.AD_UNIT.REWARDED_VIDEO;
        return a3.a(aD_UNIT);
    }
}

