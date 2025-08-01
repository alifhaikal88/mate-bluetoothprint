/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.f
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.mediation;

import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.f;
import com.applovin.impl.sdk.y;

public class c {
    private final o a;
    private final y b;
    private final a c;
    private f d;

    c(o o2, a a2) {
        this.a = o2;
        this.b = o2.F();
        this.c = a2;
    }

    public void a() {
        f f2;
        if (y.a()) {
            this.b.b("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
        }
        if ((f2 = this.d) != null) {
            f2.a();
            this.d = null;
        }
    }

    public void a(final com.applovin.impl.mediation.a.c c2, long l2) {
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Scheduling in ");
            stringBuilder.append(l2);
            stringBuilder.append("ms...");
            y2.b("AdHiddenCallbackTimeoutManager", stringBuilder.toString());
        }
        this.d = f.a((long)l2, (o)this.a, (Runnable)new Runnable(){

            public void run() {
                c.this.b;
                if (y.a()) {
                    c.this.b.b("AdHiddenCallbackTimeoutManager", "Timing out...");
                }
                c.this.c.c(c2);
            }
        });
    }

    public static interface a {
        public void c(com.applovin.impl.mediation.a.c var1);
    }

}

