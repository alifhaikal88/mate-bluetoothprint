/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.sdk;

import com.applovin.impl.sdk.c.a;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import java.util.concurrent.TimeUnit;

public class w {
    private static boolean a;

    public static void a() {
        a = true;
    }

    public static void a(o o2) {
        Long l2 = (Long)o2.a(a.Z);
        if (l2 <= 0L) {
            return;
        }
        o2.G().a((d)new ac(o2, true, "submitIntegrationErrorReport", new Runnable(){

            public void run() {
                if (a) {
                    return;
                }
                o.this.ag().a(s.a.h);
            }
        }), r.b.a, TimeUnit.SECONDS.toMillis(l2.longValue()));
    }

}

