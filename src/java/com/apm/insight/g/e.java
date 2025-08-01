/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.apm.insight.i
 *  com.apm.insight.l.r
 *  java.lang.Object
 */
package com.apm.insight.g;

import com.apm.insight.i;
import com.apm.insight.l.r;
import com.apm.insight.runtime.a.b;

public class e {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(long l2) {
        boolean bl = r.a((int)2);
        boolean bl2 = true;
        if (bl) {
            return bl2;
        }
        if (r.a((int)1024)) {
            return false;
        }
        if (b.c() != -1L) {
            if (l2 - b.c() > i.i().getLaunchCrashInterval()) return false;
        }
        if (!i.m()) return bl2;
        if (i.p() == 0) return false;
        return bl2;
    }
}

